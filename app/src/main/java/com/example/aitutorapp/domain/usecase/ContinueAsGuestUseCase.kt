package com.example.aitutorapp.domain.usecase

import com.example.aitutorapp.domain.model.AuthResult
import com.example.aitutorapp.domain.model.UserProfile
import com.example.aitutorapp.domain.repository.AuthRepository
import javax.inject.Inject

class ContinueAsGuestUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(ageAttested: Boolean): AuthResult<UserProfile> =
        authRepository.continueAsGuest(ageAttested)
}
