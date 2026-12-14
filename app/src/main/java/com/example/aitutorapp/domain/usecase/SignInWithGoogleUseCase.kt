package com.example.aitutorapp.domain.usecase

import com.example.aitutorapp.domain.model.AuthResult
import com.example.aitutorapp.domain.model.UserProfile
import com.example.aitutorapp.domain.repository.AuthRepository
import javax.inject.Inject

class SignInWithGoogleUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(
        googleIdToken: String,
        ageAttested: Boolean
    ): AuthResult<UserProfile> = authRepository.signInWithGoogle(googleIdToken, ageAttested)
}
