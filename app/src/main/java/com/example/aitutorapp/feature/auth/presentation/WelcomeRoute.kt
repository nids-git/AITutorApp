package com.example.aitutorapp.feature.auth.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.aitutorapp.feature.auth.domain.model.AuthError
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

@Composable
fun WelcomeRoute(
    onContinueToPractice: () -> Unit,
    viewModel: WelcomeViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                WelcomeEvent.ContinueToPractice -> onContinueToPractice()
            }
        }
    }
    WelcomeScreen(
        isLoading = uiState.isLoading,
        errorMessage = uiState.errorMessage,
        requiresAgeAttestation = uiState.requiresAgeAttestation,
        ageAttested = uiState.ageAttested,
        onAgeAttestationChanged = viewModel::setAgeAttested,
        onContinueWithGoogle = {
            // Capture before beginGoogleSignIn updates the StateFlow to loading.
            val ageAttested = uiState.ageAttested
            viewModel.beginGoogleSignIn()
            coroutineScope.launch {
                try {
                    viewModel.signInWithGoogleToken(
                        requestGoogleIdToken(context),
                        ageAttested = ageAttested
                    )
                } catch (_: GetCredentialCancellationException) {
                    viewModel.cancelGoogleSignIn()
                } catch (exception: CancellationException) {
                    throw exception
                } catch (_: Exception) {
                    viewModel.failGoogleSignIn(AuthError.Unknown)
                }
            }
        },
        onContinueAsGuest = { viewModel.continueAsGuest(uiState.ageAttested) }
    )
}
