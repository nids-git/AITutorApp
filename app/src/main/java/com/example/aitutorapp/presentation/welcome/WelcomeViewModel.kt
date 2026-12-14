package com.example.aitutorapp.presentation.welcome

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aitutorapp.domain.model.AuthError
import com.example.aitutorapp.domain.model.AuthResult
import com.example.aitutorapp.domain.usecase.ContinueAsGuestUseCase
import com.example.aitutorapp.domain.usecase.SignInWithGoogleUseCase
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
    private data class PendingAuth(val googleIdToken: String? = null)

    private val _uiState = MutableStateFlow(WelcomeUiState())
    val uiState: StateFlow<WelcomeUiState> = _uiState.asStateFlow()

    private val eventChannel = Channel<WelcomeEvent>(Channel.BUFFERED)
    val events = eventChannel.receiveAsFlow()
    private var pendingAuth: PendingAuth? = null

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
        if (ageAttested && _uiState.value.requiresAgeAttestation && !_uiState.value.isLoading) {
            pendingAuth?.let { pending ->
                if (pending.googleIdToken != null) signInWithGoogleToken(pending.googleIdToken, true)
                else continueAsGuest(true)
            }
        }
    }

    fun signInWithGoogleToken(idToken: String, ageAttested: Boolean) {
        pendingAuth = PendingAuth(googleIdToken = idToken)
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            when (val result = signInWithGoogle(idToken, ageAttested)) {
                is AuthResult.Success<*> -> onAuthenticated()
                is AuthResult.Failure -> handleFailure(result.error)
            }
        }
    }

    fun continueAsGuest(ageAttested: Boolean) {
        pendingAuth = PendingAuth()
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            when (val result = continueAsGuestUseCase(ageAttested)) {
                is AuthResult.Success<*> -> onAuthenticated()
                is AuthResult.Failure -> handleFailure(result.error)
            }
        }
    }

    private suspend fun onAuthenticated() {
        pendingAuth = null
        _uiState.value = WelcomeUiState()
        eventChannel.send(WelcomeEvent.ContinueToPractice)
    }

    private fun handleFailure(error: AuthError) {
        val currentState = _uiState.value
        if (error != AuthError.AgeAttestationRequired) pendingAuth = null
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

    private fun AuthError.toUserMessage():String = when (this) {
        AuthError.Cancelled -> "Sign-in was cancelled."
        AuthError.AgeAttestationRequired -> "Age confirmation is required to continue."
        AuthError.RateLimited -> "Too many attempts. Please try again later."
        AuthError.Network -> "Unable to connect. Check your internet connection and try again."
        AuthError.Unknown -> "Something went wrong. Please try again."
    }
}
