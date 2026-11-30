package com.example.aitutorapp.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.aitutorapp.presentation.navigation.AppNavHost
import com.example.aitutorapp.ui.theme.AITutorAppTheme

@Composable
fun AITutorApp() {
    AITutorAppTheme {
        AppNavHost(modifier = Modifier)
    }
}
