package com.example.aitutorapp.feature.auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aitutorapp.feature.auth.domain.model.AuthError
import com.example.aitutorapp.feature.auth.domain.model.AuthResult
import com.example.aitutorapp.feature.auth.domain.usecase.ContinueAsGuestUseCase
import com.example.aitutorapp.feature.auth.domain.usecase.SignInWithGoogleUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

@HiltViewModel
class WelcomeViewModel @Inject constructor(
    private val signInWithGoogle: SignInWithGoogleUseCase,
    private val continueAsGuestUseCase: ContinueAsGuestUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(WelcomeUiState())
    val uiState: StateFlow<WelcomeUiState> = _uiState.asStateFlow()

    private val eventChannel = Channel<WelcomeEvent>(Channel.BUFFERED)
    val events = eventChannel.receiveAsFlow()

    fun beginGoogleSignIn() {
        _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
    }

    fun cancelGoogleSignIn() {
        _uiState.value = _uiState.value.copy(isLoading = false, errorMessage = null)
    }

    fun failGoogleSignIn(error: AuthError) {
        handleFailure(error)
    }

    fun setAgeAttested(ageAttested: Boolean) {
        _uiState.value = _uiState.value.copy(ageAttested = ageAttested)
    }

    fun signInWithGoogleToken(idToken: String, ageAttested: Boolean) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            when (val result = signInWithGoogle(idToken, ageAttested)) {
                is AuthResult.Success<*> -> onAuthenticated()
                is AuthResult.Failure -> handleFailure(result.error)
            }
        }
    }

    fun continueAsGuest(ageAttested: Boolean) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            when (val result = continueAsGuestUseCase(ageAttested)) {
                is AuthResult.Success<*> -> onAuthenticated()
                is AuthResult.Failure -> handleFailure(result.error)
            }
        }
    }

    private suspend fun onAuthenticated() {
        _uiState.value = WelcomeUiState()
        eventChannel.send(WelcomeEvent.ContinueToPractice)
    }

    private fun handleFailure(error: AuthError) {
        val currentState = _uiState.value
        _uiState.value = when (error) {
            AuthError.Cancelled -> currentState.copy(isLoading = false, errorMessage = null)
            AuthError.AgeAttestationRequired -> currentState.copy(
                isLoading = false,
                errorMessage = error.toUserMessage(),
                requiresAgeAttestation = true
            )
            else -> currentState.copy(isLoading = false, errorMessage = error.toUserMessage())
        }
    }

    private fun AuthError.toUserMessage(): String = when (this) {
        AuthError.Cancelled -> "Sign-in was cancelled."
        AuthError.AgeAttestationRequired -> "Age confirmation is required to continue."
        AuthError.RateLimited -> "Too many attempts. Please try again later."
        AuthError.Network -> "Unable to connect. Check your internet connection and try again."
        AuthError.Unknown -> "Something went wrong. Please try again."
    }
}
