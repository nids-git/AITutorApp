package com.example.aitutorapp.domain.model

sealed interface AuthError {
    data object Cancelled : AuthError
    data object AgeAttestationRequired : AuthError
    data object RateLimited : AuthError
    data object Network : AuthError
    data object Unknown : AuthError
}
