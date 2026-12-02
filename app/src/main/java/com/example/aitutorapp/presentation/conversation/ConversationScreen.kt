package com.example.aitutorapp.presentation.conversation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aitutorapp.ui.components.AITutorPrimaryButton
import com.example.aitutorapp.ui.components.AITutorSecondaryButton
import com.example.aitutorapp.ui.components.AudioWaveform
import com.example.aitutorapp.ui.components.MiraAvatar
import com.example.aitutorapp.ui.theme.BackgroundCream
import com.example.aitutorapp.ui.theme.ForestGreenDark
import com.example.aitutorapp.ui.theme.PillBadgeBg
import com.example.aitutorapp.ui.theme.SageLight
import com.example.aitutorapp.ui.theme.SurfaceCard
import com.example.aitutorapp.ui.theme.SurfaceWhite
import com.example.aitutorapp.ui.theme.TextPrimary
import com.example.aitutorapp.ui.theme.TextSecondary

@Composable
fun ConversationScreen(
    onEndConversation: () -> Unit,
    modifier: Modifier = Modifier,
    scenarioTitle: String = "Weekly standup update"
) {
    var isTranscriptVisible by remember { mutableStateOf(true) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundCream)
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // Top Header & Pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = scenarioTitle,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(PillBadgeBg)
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "7.4 min left",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Center Mira Avatar & Audio Waveform
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                MiraAvatar(size = 96.dp)

                Spacer(modifier = Modifier.height(16.dp))

                AudioWaveform(height = 28.dp)

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Mira is speaking",
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Transcript section
            if (isTranscriptVisible) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Mira bubble
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(SurfaceWhite)
                            .padding(14.dp)
                    ) {
                        Text(
                            text = "How did the API access work go last week?",
                            fontSize = 14.sp,
                            color = TextPrimary,
                            lineHeight = 20.sp
                        )
                    }

                    // User bubble
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(SurfaceCard)
                            .padding(14.dp)
                    ) {
                        Text(
                            text = "You:\nI am working on this since two weeks...",
                            fontSize = 14.sp,
                            color = TextPrimary,
                            lineHeight = 20.sp
                        )
                    }
                }
            }
        }

        // Bottom Controls
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AITutorSecondaryButton(
                text = if (isTranscriptVisible) "Hide my transcript" else "Show my transcript",
                onClick = { isTranscriptVisible = !isTranscriptVisible },
                containerColor = SageLight
            )

            Spacer(modifier = Modifier.height(12.dp))

            AITutorPrimaryButton(
                text = "End conversation",
                onClick = onEndConversation,
                containerColor = ForestGreenDark
            )
        }
    }
}
