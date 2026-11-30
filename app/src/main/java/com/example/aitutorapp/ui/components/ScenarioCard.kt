package com.example.aitutorapp.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aitutorapp.ui.theme.BorderColor
import com.example.aitutorapp.ui.theme.ForestGreen
import com.example.aitutorapp.ui.theme.SurfaceWhite
import com.example.aitutorapp.ui.theme.TextPrimary
import com.example.aitutorapp.ui.theme.TextSecondary

@Composable
fun ScenarioCard(
    title: String,
    description: String,
    modifier: Modifier = Modifier,
    metaText: String? = null,
    onStartClick: (() -> Unit)? = null,
    onJustTalkClick: (() -> Unit)? = null,
    isRecommended: Boolean = false
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = SurfaceWhite
        ),
        border = BorderStroke(1.dp, BorderColor)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            if (isRecommended) {
                Text(
                    text = "Recommended for you",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = ForestGreen,
                    modifier = Modifier.padding(bottom = 6.dp)
                )
            }

            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = description,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = TextSecondary
            )

            if (metaText != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = metaText,
                    fontSize = 12.sp,
                    color = TextSecondary,
                    fontWeight = FontWeight.Medium
                )
            }

            if (onStartClick != null || onJustTalkClick != null) {
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (onStartClick != null) {
                        AITutorPrimaryButton(
                            text = "Start",
                            onClick = onStartClick,
                            modifier = Modifier.weight(1f),
                            height = 44.dp
                        )
                    }

                    if (onStartClick != null && onJustTalkClick != null) {
                        Spacer(modifier = Modifier.width(8.dp))
                    }

                    if (onJustTalkClick != null) {
                        AITutorSecondaryButton(
                            text = "Just talk",
                            onClick = onJustTalkClick,
                            modifier = Modifier.weight(1f),
                            height = 44.dp,
                            containerColor = Color.Transparent,
                            borderColor = BorderColor
                        )
                    }
                }
            }
        }
    }
}
