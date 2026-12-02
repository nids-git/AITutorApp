package com.example.aitutorapp.feature.auth.data.model

import kotlinx.serialization.Serializable

@Serializable
data class AuthSessionRequestDto(
    val idToken: String,
    val ageAttested: Boolean? = null
)

@Serializable
data class AuthSessionResponseDto(
    val accessToken: String,
    val accessTokenExpiresIn: Long,
    val refreshToken: String,
    val isNewUser: Boolean,
    val user: ProfileDto
)

@Serializable
data class RefreshRequestDto(val refreshToken: String)

@Serializable
data class TokenPairDto(
    val accessToken: String,
    val accessTokenExpiresIn: Long,
    val refreshToken: String
)

@Serializable
data class ConsentRequestDto(val version: String)

@Serializable
data class ApiErrorDto(
    val code: String,
    val message: String,
    val resetsAt: String? = null
)

@Serializable
data class ProfileDto(
    val id: String,
    val email: String?,
    val isGuest: Boolean,
    val displayName: String?,
    val roleTitle: String?,
    val goal: String?,
    val cefrLevel: String?,
    val preferredVoice: String?,
    val accentOverride: String?,
    val timezone: String,
    val consentVersion: String?,
    val createdAt: String
)
