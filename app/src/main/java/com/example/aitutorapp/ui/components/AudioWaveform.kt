package com.example.aitutorapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.aitutorapp.ui.theme.ForestGreen

@Composable
fun AudioWaveform(
    modifier: Modifier = Modifier,
    activeColor: Color = ForestGreen,
    barWidth: Dp = 4.dp,
    height: Dp = 24.dp
) {
    val barHeights = listOf(0.4f, 0.7f, 1.0f, 0.6f, 0.85f, 0.5f, 0.3f)

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        barHeights.forEach { fraction ->
            Box(
                modifier = Modifier
                    .width(barWidth)
                    .height(height * fraction)
                    .clip(RoundedCornerShape(50))
                    .background(activeColor)
            )
        }
    }
}
