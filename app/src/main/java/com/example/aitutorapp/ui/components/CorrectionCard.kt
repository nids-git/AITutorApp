package com.example.aitutorapp.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aitutorapp.ui.theme.AccentRed
import com.example.aitutorapp.ui.theme.BorderColor
import com.example.aitutorapp.ui.theme.ForestGreen
import com.example.aitutorapp.ui.theme.SurfaceWhite
import com.example.aitutorapp.ui.theme.TextPrimary
import com.example.aitutorapp.ui.theme.TextSecondary

@Composable
fun CorrectionCard(
    originalText: String,
    correctedText: String,
    explanationText: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        border = BorderStroke(1.dp, BorderColor)
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
        ) {
            Text(
                text = originalText,
                fontSize = 14.sp,
                color = AccentRed,
                textDecoration = TextDecoration.LineThrough,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = correctedText,
                fontSize = 15.sp,
                color = ForestGreen,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = explanationText,
                fontSize = 12.sp,
                color = TextSecondary,
                fontStyle = FontStyle.Italic
            )
        }
    }
}
