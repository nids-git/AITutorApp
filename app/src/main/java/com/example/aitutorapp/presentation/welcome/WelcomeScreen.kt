package com.example.aitutorapp.presentation.welcome

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Checkbox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aitutorapp.ui.components.AITutorPrimaryButton
import com.example.aitutorapp.ui.components.AITutorSecondaryButton
import com.example.aitutorapp.ui.components.MiraAvatar
import com.example.aitutorapp.ui.theme.BackgroundCream
import com.example.aitutorapp.ui.theme.AccentRed
import com.example.aitutorapp.ui.theme.BorderColor
import com.example.aitutorapp.ui.theme.SageLight
import com.example.aitutorapp.ui.theme.TextPrimary
import com.example.aitutorapp.ui.theme.TextSecondary

@Composable
fun WelcomeScreen(
    onContinueWithGoogle: () -> Unit,
    onContinueAsGuest: () -> Unit,
    isLoading: Boolean = false,
    errorMessage: String? = null,
    requiresAgeAttestation: Boolean = false,
    ageAttested: Boolean = false,
    onAgeAttestationChanged: (Boolean) -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundCream)
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            horizontalAlignment = Alignment.Start,
            modifier = Modifier.fillMaxWidth()
        ) {
            Spacer(modifier = Modifier.height(48.dp))

            MiraAvatar(size = 64.dp)

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Practice speaking\nEnglish. 10 minutes\na day.",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                lineHeight = 36.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "No one is judging. Just you and Mira.",
                fontSize = 16.sp,
                color = TextSecondary
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            if (errorMessage != null) {
                Text(
                    text = errorMessage,
                    fontSize = 13.sp,
                    color = AccentRed,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
            }
            if (requiresAgeAttestation) {
                androidx.compose.foundation.layout.Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    Checkbox(
                        checked = ageAttested,
                        onCheckedChange = onAgeAttestationChanged,
                        enabled = !isLoading
                    )
                    Text(
                        text = "I confirm that I meet the age requirement.",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.padding(bottom = 12.dp))
            }
            if (!requiresAgeAttestation) {
                AITutorPrimaryButton(
                    text = "Continue with Google",
                    onClick = onContinueWithGoogle,
                    enabled = !isLoading
                )

                Spacer(modifier = Modifier.height(12.dp))

                AITutorSecondaryButton(
                    text = "Continue as guest",
                    onClick = onContinueAsGuest,
                    enabled = !isLoading,
                    containerColor = SageLight
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "You will be speaking in about a minute.",
                fontSize = 12.sp,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
        }
    }
}
