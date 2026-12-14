package com.example.aitutorapp.presentation.report

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aitutorapp.ui.components.AITutorPrimaryButton
import com.example.aitutorapp.ui.components.AITutorSecondaryButton
import com.example.aitutorapp.ui.components.AITutorTextButton
import com.example.aitutorapp.ui.components.CorrectionCard
import com.example.aitutorapp.ui.theme.BackgroundCream
import com.example.aitutorapp.ui.theme.BorderColor
import com.example.aitutorapp.ui.theme.ForestGreen
import com.example.aitutorapp.ui.theme.SageLight
import com.example.aitutorapp.ui.theme.SurfaceWhite
import com.example.aitutorapp.ui.theme.TextPrimary
import com.example.aitutorapp.ui.theme.TextSecondary

@Composable
fun SessionReportScreen(
    uiState: SessionReportUiState,
    onDone: () -> Unit,
    onStartShortCall: () -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundCream)
            .padding(20.dp)
    ) {
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Session report", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = TextSecondary)
            AITutorTextButton(text = "Done", onClick = onDone, color = ForestGreen)
        }

        when {
            uiState.isLoading -> Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator()
                    Spacer(Modifier.height(16.dp))
                    Text(
                        if (uiState.isPending) "Mira is preparing your report…" else "Loading your report…",
                        color = TextSecondary,
                        textAlign = TextAlign.Center
                    )
                }
            }
            uiState.report == null -> Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    uiState.errorMessage ?: "Couldn't load your session report.",
                    color = TextSecondary,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(16.dp))
                AITutorSecondaryButton(text = "Try again", onClick = onRetry)
            }
            else -> {
                val report = requireNotNull(uiState.report)
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                ) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "You spoke for ${formatDuration(report.speakingMs)}.",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        lineHeight = 28.sp
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(report.outcomeText, fontSize = 14.sp, color = TextSecondary, lineHeight = 20.sp)

                    Spacer(Modifier.height(24.dp))
                    Text("Worth fixing", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    Spacer(Modifier.height(10.dp))
                    if (report.corrections.isEmpty()) {
                        Text("No corrections this time. Keep practicing!", fontSize = 14.sp, color = TextSecondary)
                    } else {
                        report.corrections.forEach { correction ->
                            CorrectionCard(
                                originalText = correction.original,
                                correctedText = correction.corrected,
                                explanationText = correction.explanation
                            )
                            Spacer(Modifier.height(10.dp))
                        }
                    }

                    if (report.phrases.isNotEmpty()) {
                        Spacer(Modifier.height(14.dp))
                        Text("Phrases to keep", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Spacer(Modifier.height(10.dp))
                        report.phrases.forEach { phrase ->
                            ReportTextCard(phrase)
                            Spacer(Modifier.height(8.dp))
                        }
                    }

                    Spacer(Modifier.height(16.dp))
                    Text("Try next time", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    Spacer(Modifier.height(10.dp))
                    ReportTextCard(report.tomorrowText)

                    Spacer(Modifier.height(28.dp))
                    AITutorPrimaryButton(text = "Start another conversation", onClick = onStartShortCall)
                    Spacer(Modifier.height(12.dp))
                    AITutorSecondaryButton(text = "Done", onClick = onDone, containerColor = SageLight)
                    Spacer(Modifier.height(20.dp))
                }
            }
        }
    }
}

@Composable
private fun ReportTextCard(text: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        border = BorderStroke(1.dp, BorderColor)
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            color = TextPrimary,
            modifier = Modifier.padding(14.dp),
            lineHeight = 20.sp
        )
    }
}

private fun formatDuration(speakingMs: Long): String {
    val totalSeconds = speakingMs.coerceAtLeast(0) / 1_000
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return if (minutes > 0) "$minutes minute${if (minutes == 1L) "" else "s"} $seconds seconds"
    else "$seconds seconds"
}
