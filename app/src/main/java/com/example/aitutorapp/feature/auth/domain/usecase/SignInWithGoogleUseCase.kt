package com.example.aitutorapp.feature.auth.domain.usecase

import com.example.aitutorapp.feature.auth.domain.model.AuthResult
import com.example.aitutorapp.feature.auth.domain.model.UserProfile
import com.example.aitutorapp.feature.auth.domain.repository.AuthRepository
import javax.inject.Inject

class SignInWithGoogleUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(
        googleIdToken: String,
        ageAttested: Boolean
    ): AuthResult<UserProfile> = authRepository.signInWithGoogle(googleIdToken, ageAttested)
}
