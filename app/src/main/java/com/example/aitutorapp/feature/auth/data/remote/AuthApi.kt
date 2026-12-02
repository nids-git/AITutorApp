package com.example.aitutorapp.feature.auth.data.remote

import com.example.aitutorapp.feature.auth.data.model.AuthSessionRequestDto
import com.example.aitutorapp.feature.auth.data.model.AuthSessionResponseDto
import com.example.aitutorapp.feature.auth.data.model.ConsentRequestDto
import com.example.aitutorapp.feature.auth.data.model.ProfileDto
import com.example.aitutorapp.feature.auth.data.model.RefreshRequestDto
import com.example.aitutorapp.feature.auth.data.model.TokenPairDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface AuthApi {
    @POST("auth/session")
    suspend fun createSession(@Body request: AuthSessionRequestDto): AuthSessionResponseDto

    @POST("auth/refresh")
    suspend fun refresh(@Body request: RefreshRequestDto): TokenPairDto
}

interface ProfileApi {
    @GET("me")
    suspend fun getMe(@Header("Authorization") bearerToken: String): ProfileDto

    @POST("me/consent")
    suspend fun recordConsent(
        @Header("Authorization") bearerToken: String,
        @Body request: ConsentRequestDto
    ): ProfileDto
}
