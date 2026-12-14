package com.example.aitutorapp.data.remote

import com.example.aitutorapp.data.model.AuthSessionRequestDto
import com.example.aitutorapp.data.model.AuthSessionResponseDto
import com.example.aitutorapp.data.model.ConsentRequestDto
import com.example.aitutorapp.data.model.StartSessionRequestDto
import com.example.aitutorapp.data.model.StartSessionResponseDto
import com.example.aitutorapp.data.model.ProfileDto
import com.example.aitutorapp.data.model.RefreshRequestDto
import com.example.aitutorapp.data.model.TokenPairDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import okhttp3.ResponseBody
import retrofit2.Response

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

interface ConversationApi {
    @POST("sessions")
    suspend fun startSession(
        @Header("Authorization") bearerToken: String,
        @Body request: StartSessionRequestDto
    ): StartSessionResponseDto

    @POST("sessions/{id}/end")
    suspend fun endSession(
        @Header("Authorization") bearerToken: String,
        @Path("id") sessionId: String
    )

    @GET("sessions/{id}/report")
    suspend fun getSessionReport(
        @Header("Authorization") bearerToken: String,
        @Path("id") sessionId: String
    ): Response<ResponseBody>
}
