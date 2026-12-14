package com.example.aitutorapp.presentation.conversation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aitutorapp.ui.components.AITutorPrimaryButton
import com.example.aitutorapp.ui.components.AITutorSecondaryButton
import com.example.aitutorapp.ui.components.AudioWaveform
import com.example.aitutorapp.ui.components.MiraAvatar
import com.example.aitutorapp.ui.theme.BackgroundCream
import com.example.aitutorapp.ui.theme.AccentRed
import com.example.aitutorapp.ui.theme.ForestGreenDark
import com.example.aitutorapp.ui.theme.PillBadgeBg
import com.example.aitutorapp.ui.theme.SageLight
import com.example.aitutorapp.ui.theme.TextPrimary
import com.example.aitutorapp.ui.theme.TextSecondary

@Composable
fun ConversationScreen(
    onEndConversation: () -> Unit,
    modifier: Modifier = Modifier,
    scenarioTitle: String,
    uiState: ConversationUiState,
    onToggleMute: () -> Unit,
    onAcceptRecordingConsent: () -> Unit,
    onDeclineRecordingConsent: () -> Unit,
    onRetry: () -> Unit
) {
    if (uiState.requiresRecordingConsent) {
        AlertDialog(
            onDismissRequest = {
                if (!uiState.isSubmittingConsent) onDeclineRecordingConsent()
            },
            title = { Text("Recording consent") },
            text = {
                Column {
                    Text("Your conversation audio may be recorded to provide this session. Consent is required before starting. You can end a session at any time.")
                    if (uiState.errorMessage != null) {
                        Spacer(Modifier.height(12.dp))
                        Text(uiState.errorMessage, color = AccentRed)
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = onAcceptRecordingConsent,
                    enabled = !uiState.isSubmittingConsent
                ) {
                    Text(if (uiState.isSubmittingConsent) "Saving…" else "I agree")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = onDeclineRecordingConsent,
                    enabled = !uiState.isSubmittingConsent
                ) {
                    Text("Not now")
                }
            }
        )
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundCream)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(scenarioTitle, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(PillBadgeBg)
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        if (uiState.isConnecting) "Connecting" else formatTime(uiState.secondsRemaining),
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 72.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                MiraAvatar(size = 96.dp)
                Spacer(Modifier.height(20.dp))
                if (uiState.isConnected) AudioWaveform(height = 28.dp)
                else if (uiState.isConnecting) CircularProgressIndicator()
                Spacer(Modifier.height(12.dp))
                Text(
                    text = when {
                        uiState.isConnecting -> "Connecting to Mira…"
                        uiState.isConnected -> if (uiState.isMuted) "Microphone muted" else "Connected — start speaking"
                        else -> "Couldn't start the conversation"
                    },
                    fontSize = 14.sp,
                    color = TextSecondary,
                    textAlign = TextAlign.Center
                )
                if (uiState.errorMessage != null) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = uiState.errorMessage,
                        fontSize = 13.sp,
                        color = TextSecondary,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (!uiState.isConnected && !uiState.isConnecting) {
                AITutorSecondaryButton(
                    text = "Try again",
                    onClick = onRetry,
                    containerColor = SageLight
                )
                Spacer(Modifier.height(12.dp))
            } else if (uiState.isConnected) {
                AITutorSecondaryButton(
                    text = if (uiState.isMuted) "Turn microphone on" else "Mute microphone",
                    onClick = onToggleMute,
                    enabled = !uiState.isEnding,
                    containerColor = SageLight
                )
                Spacer(Modifier.height(12.dp))
            }
            AITutorPrimaryButton(
                text = when {
                    uiState.isEnding -> "Ending…"
                    uiState.isConnecting || uiState.isConnected -> "End conversation"
                    else -> "Back to Home"
                },
                onClick = onEndConversation,
                enabled = !uiState.isEnding,
                containerColor = ForestGreenDark
            )
        }
    }
}

private fun formatTime(seconds: Int): String =
    "${seconds.coerceAtLeast(0) / 60}:${(seconds.coerceAtLeast(0) % 60).toString().padStart(2, '0')} left"
