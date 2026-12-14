package com.example.aitutorapp.data.storage

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.aitutorapp.domain.repository.TokenStorage
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.authTokenDataStore by preferencesDataStore(name = "auth_tokens")

class TokenStore @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : TokenStorage {
    override fun observeAccessToken(): Flow<String?> = dataStore.data.map { it[ACCESS_TOKEN] }

    override suspend fun getAccessToken(): String? = observeAccessToken().first()

    override suspend fun saveTokens(
        accessToken: String,
        refreshToken: String,
        expiresInSeconds: Long
    ) {
        dataStore.edit { preferences ->
            preferences[ACCESS_TOKEN] = accessToken
            preferences[REFRESH_TOKEN] = refreshToken
            preferences[ACCESS_TOKEN_EXPIRES_AT] =
                System.currentTimeMillis() + expiresInSeconds.coerceAtMost(Long.MAX_VALUE / 1_000) * 1_000
        }
    }

    override suspend fun getRefreshToken(): String? =
        dataStore.data.map { it[REFRESH_TOKEN] }.first()

    override suspend fun clear() {
        dataStore.edit { preferences ->
            preferences.remove(ACCESS_TOKEN)
            preferences.remove(REFRESH_TOKEN)
            preferences.remove(ACCESS_TOKEN_EXPIRES_AT)
        }
    }

    private companion object {
        val ACCESS_TOKEN = stringPreferencesKey("access_token")
        val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
        val ACCESS_TOKEN_EXPIRES_AT = longPreferencesKey("access_token_expires_at")
    }
}

val Context.authTokens: DataStore<Preferences>
    get() = authTokenDataStore
