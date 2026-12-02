package com.example.aitutorapp.feature.auth.domain.repository

import com.example.aitutorapp.feature.auth.domain.model.AuthResult
import com.example.aitutorapp.feature.auth.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun signInWithGoogle(googleIdToken: String, ageAttested: Boolean): AuthResult<UserProfile>
    suspend fun continueAsGuest(ageAttested: Boolean): AuthResult<UserProfile>
    suspend fun signOut(): AuthResult<Unit>
    fun observeSession(): Flow<Boolean>
}
