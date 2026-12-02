package com.example.aitutorapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aitutorapp.feature.auth.presentation.WelcomeRoute
import com.example.aitutorapp.ui.components.NavTab
import com.example.aitutorapp.presentation.conversation.ConversationScreen
import com.example.aitutorapp.presentation.history.HistoryScreen
import com.example.aitutorapp.presentation.home.HomeScreen
import com.example.aitutorapp.presentation.onboarding.LevelResultScreen
import com.example.aitutorapp.presentation.onboarding.PlacementScreen
import com.example.aitutorapp.presentation.permission.MicPermissionRoute
import com.example.aitutorapp.presentation.profile.ProfileScreen
import com.example.aitutorapp.presentation.report.SessionReportScreen
import com.example.aitutorapp.presentation.usage.DailyLimitScreen

@Composable
fun AppNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    var currentScenarioTitle by remember { mutableStateOf("Weekly standup update") }

    fun selectTab(tab: NavTab) {
        navController.navigate(
            when (tab) {
                NavTab.HOME -> "home"
                NavTab.HISTORY -> "history"
                NavTab.PROFILE -> "profile"
            }
        ) {
            launchSingleTop = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = "welcome",
        modifier = modifier
    ) {
        composable("welcome") {
            WelcomeRoute(onContinueToPractice = { navController.navigate("mic_permission") })
        }
        composable("mic_permission") {
            MicPermissionRoute(onPermissionGranted = { navController.navigate("placement") })
        }
        composable("placement") {
            PlacementScreen(onSkipForNow = { navController.navigate("home") })
        }
        composable("level_result") {
            LevelResultScreen(onStartFirstConversation = { navController.navigate("home") })
        }
        composable("home") {
            HomeScreen(
                onStartScenario = { scenario ->
                    currentScenarioTitle = scenario
                    navController.navigate("conversation")
                },
                onTabSelected = ::selectTab
            )
        }
        composable("conversation") {
            ConversationScreen(
                scenarioTitle = currentScenarioTitle,
                onEndConversation = { navController.navigate("session_report") }
            )
        }
        composable("session_report") {
            SessionReportScreen(
                onDone = { navController.navigate("home") },
                onStartShortCall = { navController.navigate("conversation") },
                onShowTranscript = { navController.navigate("daily_limit") }
            )
        }
        composable("history") {
            HistoryScreen(
                onSelectPastSession = { scenario ->
                    currentScenarioTitle = scenario
                    navController.navigate("session_report")
                },
                onTabSelected = ::selectTab
            )
        }
        composable("profile") {
            ProfileScreen(
                onSignInToSave = { navController.navigate("welcome") },
                onDeleteAccount = { navController.navigate("welcome") },
                onTabSelected = ::selectTab
            )
        }
        composable("daily_limit") {
            DailyLimitScreen(onReadTodayReport = { navController.navigate("session_report") })
        }
    }
}
