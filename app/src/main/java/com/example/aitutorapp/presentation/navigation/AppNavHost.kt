package com.example.aitutorapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.aitutorapp.presentation.welcome.WelcomeRoute
import com.example.aitutorapp.ui.components.NavTab
import com.example.aitutorapp.presentation.conversation.ConversationRoute
import com.example.aitutorapp.presentation.history.HistoryScreen
import com.example.aitutorapp.presentation.home.HomeScreen
import com.example.aitutorapp.presentation.onboarding.LevelResultScreen
import com.example.aitutorapp.presentation.onboarding.PlacementScreen
import com.example.aitutorapp.presentation.permission.MicPermissionRoute
import com.example.aitutorapp.presentation.profile.ProfileScreen
import com.example.aitutorapp.presentation.report.SessionReportRoute
import com.example.aitutorapp.presentation.usage.DailyLimitScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    sessionViewModel: AppSessionViewModel = hiltViewModel()
) {
    val isAuthenticated by sessionViewModel.isAuthenticated.collectAsState()
    if (isAuthenticated == null) return

    val navController = rememberNavController()
    var currentScenarioTitle by remember { mutableStateOf("Weekly standup update") }

    LaunchedEffect(isAuthenticated) {
        if (isAuthenticated == false) {
            navController.navigate("welcome") {
                popUpTo(navController.graph.id) { inclusive = true }
                launchSingleTop = true
            }
        }
    }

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
        startDestination = if (isAuthenticated == true) "home" else "welcome",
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
            ConversationRoute(
                scenarioTitle = currentScenarioTitle,
                onEndConversation = { sessionId ->
                    navController.navigate("session_report/$sessionId") {
                        popUpTo("conversation") { inclusive = true }
                    }
                },
                onExitWithoutSession = {
                    navController.navigate("home") {
                        popUpTo("conversation") { inclusive = true }
                    }
                }
            )
        }
        composable("session_report/{sessionId}") {
            SessionReportRoute(
                onDone = {
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = false }
                        launchSingleTop = true
                    }
                },
                onStartShortCall = { navController.navigate("conversation") }
            )
        }
        // The current history screen is still using sample entries without backend session IDs.
        composable("session_report") {
            SessionReportRoute(
                onDone = { navController.navigate("home") },
                onStartShortCall = { navController.navigate("conversation") }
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
