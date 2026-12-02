package com.example.aitutorapp.feature.auth.domain.model

sealed interface AuthError {
    data object Cancelled : AuthError
    data object AgeAttestationRequired : AuthError
    data object RateLimited : AuthError
    data object Network : AuthError
    data object Unknown : AuthError
}
