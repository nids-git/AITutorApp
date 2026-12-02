package com.example.aitutorapp.feature.auth.presentation

data class WelcomeUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val requiresAgeAttestation: Boolean = false,
    val ageAttested: Boolean = false
)

sealed interface WelcomeEvent {
    data object ContinueToPractice : WelcomeEvent
}
