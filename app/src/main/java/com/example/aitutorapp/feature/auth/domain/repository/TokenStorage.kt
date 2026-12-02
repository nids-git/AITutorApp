package com.example.aitutorapp.feature.auth.domain.repository

import kotlinx.coroutines.flow.Flow

interface TokenStorage {
    fun observeAccessToken(): Flow<String?>
    suspend fun saveTokens(accessToken: String, refreshToken: String, expiresInSeconds: Long)
    suspend fun getRefreshToken(): String?
    suspend fun clear()
}
