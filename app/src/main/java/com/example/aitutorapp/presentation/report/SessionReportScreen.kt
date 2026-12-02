package com.example.aitutorapp.presentation.report

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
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
    onDone: () -> Unit,
    onStartShortCall: () -> Unit,
    onShowTranscript: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundCream)
            .padding(20.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(12.dp))

        // Top bar with Done button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Session report",
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = TextSecondary
            )

            AITutorTextButton(
                text = "Done",
                onClick = onDone,
                color = ForestGreen
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "You spoke for 4 minutes 20 seconds.",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary,
            lineHeight = 28.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "You got through the whole standup and handled the follow-up question.",
            fontSize = 14.sp,
            color = TextSecondary,
            lineHeight = 20.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Section: Worth fixing
        Text(
            text = "Worth fixing",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(10.dp))

        CorrectionCard(
            originalText = "I am working on this since two weeks.",
            correctedText = "I've been working on this for two weeks.",
            explanationText = "Use 'for' for a duration, 'since' for a point in time."
        )

        Spacer(modifier = Modifier.height(10.dp))

        CorrectionCard(
            originalText = "She don't know the answer.",
            correctedText = "She doesn't know the answers.",
            explanationText = "With he, she or it, use 'doesn't'."
        )

        Spacer(modifier = Modifier.height(10.dp))

        CorrectionCard(
            originalText = "Can you explain me the plan?",
            correctedText = "Can you explain the plan to me?",
            explanationText = "'Explain' takes 'to' before the person."
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Section: Two phrases worth minding
        Text(
            text = "Two phrases worth minding",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(10.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
            border = BorderStroke(1.dp, BorderColor)
        ) {
            Text(
                text = "I'm blocked on the API access. Could you help me chase it?",
                fontSize = 14.sp,
                color = TextPrimary,
                modifier = Modifier.padding(14.dp),
                lineHeight = 20.sp
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
            border = BorderStroke(1.dp, BorderColor)
        ) {
            Text(
                text = "Let me circle back on that tomorrow.",
                fontSize = 14.sp,
                color = TextPrimary,
                modifier = Modifier.padding(14.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Section: Try tomorrow
        Text(
            text = "Try tomorrow",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(10.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
            border = BorderStroke(1.dp, BorderColor)
        ) {
            Text(
                text = "You said \"basically\" nine times. Try the silent pause and keep it under three.",
                fontSize = 14.sp,
                color = TextPrimary,
                modifier = Modifier.padding(14.dp),
                lineHeight = 20.sp
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        AITutorPrimaryButton(
            text = "Start short call",
            onClick = onStartShortCall
        )

        Spacer(modifier = Modifier.height(12.dp))

        AITutorSecondaryButton(
            text = "Show transcript",
            onClick = onShowTranscript,
            containerColor = SageLight
        )

        Spacer(modifier = Modifier.height(12.dp))

        AITutorSecondaryButton(
            text = "Done",
            onClick = onDone,
            containerColor = SageLight
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}
