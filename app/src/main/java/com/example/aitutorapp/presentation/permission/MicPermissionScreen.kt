package com.example.aitutorapp.presentation.permission

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aitutorapp.ui.components.AITutorPrimaryButton
import com.example.aitutorapp.ui.components.MiraAvatar
import com.example.aitutorapp.ui.theme.BackgroundCream
import com.example.aitutorapp.ui.theme.BorderColor
import com.example.aitutorapp.ui.theme.ForestGreen
import com.example.aitutorapp.ui.theme.SurfaceWhite
import com.example.aitutorapp.ui.theme.TextPrimary
import com.example.aitutorapp.ui.theme.TextSecondary

@Composable
fun MicPermissionScreen(
    isDeniedState: Boolean,
    requiresSettings: Boolean,
    onAllowMicrophone: () -> Unit,
    onOpenSettings: () -> Unit,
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
        Spacer(modifier = Modifier.height(32.dp))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            MiraAvatar(
                size = 80.dp,
                showMicIcon = true
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = if (isDeniedState) "Microphone access is needed" else "Mira needs your\nmicrophone",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                textAlign = TextAlign.Center,
                lineHeight = 30.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = if (isDeniedState)
                    "Without microphone access, Mira cannot hear your spoken responses or provide real-time speaking feedback."
                else
                    "So she can hear you speak. Your mic is only used for your practice sessions.",
                fontSize = 15.sp,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                lineHeight = 22.sp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            if (isDeniedState) {
                Spacer(modifier = Modifier.height(24.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    border = BorderStroke(1.dp, BorderColor)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = if (requiresSettings) {
                                "Microphone access is required. Open app settings and allow microphone access to continue."
                            } else {
                                "Please allow microphone access when prompted to continue with speaking practice."
                            },
                            fontSize = 13.sp,
                            color = ForestGreen,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            AITutorPrimaryButton(
                text = when {
                    requiresSettings -> "Open app settings"
                    isDeniedState -> "Try again"
                    else -> "Allow microphone"
                },
                onClick = if (requiresSettings) onOpenSettings else onAllowMicrophone
            )
        }
    }
}
