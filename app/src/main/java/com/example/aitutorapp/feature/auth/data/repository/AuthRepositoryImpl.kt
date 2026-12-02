package com.example.aitutorapp.feature.auth.data.repository

import android.util.Log
import com.example.aitutorapp.feature.auth.data.FirebaseIdentityDataSource
import com.example.aitutorapp.feature.auth.data.mapper.toDomain
import com.example.aitutorapp.feature.auth.data.model.ApiErrorDto
import com.example.aitutorapp.feature.auth.data.model.AuthSessionRequestDto
import com.example.aitutorapp.feature.auth.data.remote.AuthApi
import com.example.aitutorapp.feature.auth.domain.model.AuthError
import com.example.aitutorapp.feature.auth.domain.model.AuthResult
import com.example.aitutorapp.feature.auth.domain.model.UserProfile
import com.example.aitutorapp.feature.auth.domain.repository.AuthRepository
import com.example.aitutorapp.feature.auth.domain.repository.TokenStorage
import com.google.firebase.FirebaseNetworkException
import com.google.gson.Gson
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException

class AuthRepositoryImpl @Inject constructor(
    private val authApi: AuthApi,
    private val identityDataSource: FirebaseIdentityDataSource,
    private val tokenStorage: TokenStorage
) : AuthRepository {
    override suspend fun signInWithGoogle(
        googleIdToken: String,
        ageAttested: Boolean
    ): AuthResult<UserProfile> = exchangeFirebaseToken(ageAttested) {
        identityDataSource.signInWithGoogleIdToken(googleIdToken)
    }

    override suspend fun continueAsGuest(ageAttested: Boolean): AuthResult<UserProfile> =
        exchangeFirebaseToken(ageAttested) { identityDataSource.continueAsGuest() }

    private suspend fun exchangeFirebaseToken(
        ageAttested: Boolean,
        getFirebaseToken: suspend () -> String
    ): AuthResult<UserProfile> = try {
        Log.d("AuthRepository", "Exchanging Firebase token with ageAttested=$ageAttested")
        val response = authApi.createSession(
            AuthSessionRequestDto(
                idToken = getFirebaseToken(),
                ageAttested = ageAttested.takeIf { it }
            )
        )
        tokenStorage.saveTokens(
            accessToken = response.accessToken,
            refreshToken = response.refreshToken,
            expiresInSeconds = response.accessTokenExpiresIn
        )
        AuthResult.Success(response.user.toDomain())
    } catch (exception: CancellationException) {
        throw exception
    } catch (exception: HttpException) {
        AuthResult.Failure(exception.toAuthError())
    } catch (exception: IOException) {
        AuthResult.Failure(AuthError.Network)
    } catch (exception: FirebaseNetworkException) {
        AuthResult.Failure(AuthError.Network)
    } catch (exception: Exception) {
        AuthResult.Failure(AuthError.Unknown)
    }

    override suspend fun signOut(): AuthResult<Unit> = try {
        identityDataSource.signOut()
        tokenStorage.clear()
        AuthResult.Success(Unit)
    } catch (exception: CancellationException) {
        throw exception
    } catch (exception: Exception) {
        AuthResult.Failure(AuthError.Unknown)
    }

    override fun observeSession(): Flow<Boolean> =
        tokenStorage.observeAccessToken().map { token -> !token.isNullOrBlank() }

    private fun HttpException.toAuthError(): AuthError {
        val apiError = runCatching {
            response()?.errorBody()?.charStream()?.use { Gson().fromJson(it, ApiErrorDto::class.java) }
        }.getOrNull()
        Log.w("AuthRepository", "Session exchange failed with API code=${apiError?.code ?: "unknown"}")
        return when (apiError?.code) {
            "AGE_ATTESTATION_REQUIRED" -> AuthError.AgeAttestationRequired
            "RATE_LIMITED", "DAILY_LIMIT_REACHED" -> AuthError.RateLimited
            else -> AuthError.Unknown
        }
    }
}
