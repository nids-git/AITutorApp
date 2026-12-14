package com.example.aitutorapp.domain.repository

import kotlinx.coroutines.flow.Flow

interface TokenStorage {
    fun observeAccessToken(): Flow<String?>
    suspend fun getAccessToken(): String?
    suspend fun saveTokens(accessToken: String, refreshToken: String, expiresInSeconds: Long)
    suspend fun getRefreshToken(): String?
    suspend fun clear()
}
