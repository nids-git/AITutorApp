package com.example.aitutorapp.feature.auth.domain.usecase

import com.example.aitutorapp.feature.auth.domain.model.AuthResult
import com.example.aitutorapp.feature.auth.domain.repository.AuthRepository
import javax.inject.Inject

class SignOutUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(): AuthResult<Unit> = authRepository.signOut()
}
