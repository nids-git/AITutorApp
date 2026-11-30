package com.example.aitutorapp.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.aitutorapp.ui.components.NavTab
import com.example.aitutorapp.ui.screens.ConversationScreen
import com.example.aitutorapp.ui.screens.DailyLimitScreen
import com.example.aitutorapp.ui.screens.HistoryScreen
import com.example.aitutorapp.ui.screens.HomeScreen
import com.example.aitutorapp.ui.screens.LevelResultScreen
import com.example.aitutorapp.ui.screens.MicPermissionScreen
import com.example.aitutorapp.ui.screens.PlacementScreen
import com.example.aitutorapp.ui.screens.ProfileScreen
import com.example.aitutorapp.ui.screens.SessionReportScreen
import com.example.aitutorapp.ui.screens.WelcomeScreen
import com.example.aitutorapp.ui.theme.AITutorAppTheme
import com.example.aitutorapp.ui.theme.BackgroundCream

enum class Screen {
    WELCOME,
    MIC_PERMISSION,
    PLACEMENT,
    LEVEL_RESULT,
    HOME,
    CONVERSATION,
    SESSION_REPORT,
    HISTORY,
    PROFILE,
    DAILY_LIMIT
}

@Composable
fun AITutorApp() {
    AITutorAppTheme {
        var currentScreen by remember { mutableStateOf(Screen.WELCOME) }
        var isGuestUser by remember { mutableStateOf(false) }
        var currentScenarioTitle by remember { mutableStateOf("Weekly standup update") }

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = BackgroundCream
        ) { innerPadding ->
            val modifier = Modifier.padding(innerPadding)

            when (currentScreen) {
                // 1. Welcome Screen
                Screen.WELCOME -> {
                    WelcomeScreen(
                        onContinueWithGoogle = {
                            isGuestUser = false
                            currentScreen = Screen.MIC_PERMISSION
                        },
                        onContinueAsGuest = {
                            isGuestUser = true
                            currentScreen = Screen.MIC_PERMISSION
                        },
                        modifier = modifier
                    )
                }

                // 2. Mic Permission Screen (Includes "If denied" branch)
                Screen.MIC_PERMISSION -> {
                    MicPermissionScreen(
                        onAllowMicrophone = { currentScreen = Screen.PLACEMENT },
                        onSkipDenied = { currentScreen = Screen.HOME },
                        modifier = modifier
                    )
                }

                // 3. Placement Screen ("Skip" goes directly to Home, bypassing Level Result)
                Screen.PLACEMENT -> {
                    PlacementScreen(
                        onSkipForNow = { currentScreen = Screen.HOME },
                        modifier = modifier
                    )
                }

                // 4. Level Result Screen
                Screen.LEVEL_RESULT -> {
                    LevelResultScreen(
                        onStartFirstConversation = { currentScreen = Screen.HOME },
                        modifier = modifier
                    )
                }

                // 5. Home Screen (Hub with Bottom Tabs)
                Screen.HOME -> {
                    HomeScreen(
                        onStartScenario = { scenario ->
                            currentScenarioTitle = scenario
                            currentScreen = Screen.CONVERSATION
                        },
                        onTabSelected = { tab ->
                            currentScreen = when (tab) {
                                NavTab.HOME -> Screen.HOME
                                NavTab.HISTORY -> Screen.HISTORY
                                NavTab.PROFILE -> Screen.PROFILE
                            }
                        },
                        modifier = modifier
                    )
                }

                // 6. Conversation Screen
                Screen.CONVERSATION -> {
                    ConversationScreen(
                        scenarioTitle = currentScenarioTitle,
                        onEndConversation = { currentScreen = Screen.SESSION_REPORT },
                        modifier = modifier
                    )
                }

                // 7. Session Report Screen ("Done" loops back to Home)
                Screen.SESSION_REPORT -> {
                    SessionReportScreen(
                        onDone = { currentScreen = Screen.HOME },
                        onStartShortCall = { currentScreen = Screen.CONVERSATION },
                        onShowTranscript = { currentScreen = Screen.DAILY_LIMIT },
                        modifier = modifier
                    )
                }

                // History Tab Screen
                Screen.HISTORY -> {
                    HistoryScreen(
                        onSelectPastSession = { scenario ->
                            currentScenarioTitle = scenario
                            currentScreen = Screen.SESSION_REPORT
                        },
                        onTabSelected = { tab ->
                            currentScreen = when (tab) {
                                NavTab.HOME -> Screen.HOME
                                NavTab.HISTORY -> Screen.HISTORY
                                NavTab.PROFILE -> Screen.PROFILE
                            }
                        },
                        modifier = modifier
                    )
                }

                // Profile Tab Screen
                Screen.PROFILE -> {
                    ProfileScreen(
                        onSignInToSave = { currentScreen = Screen.WELCOME },
                        onDeleteAccount = { currentScreen = Screen.WELCOME },
                        onTabSelected = { tab ->
                            currentScreen = when (tab) {
                                NavTab.HOME -> Screen.HOME
                                NavTab.HISTORY -> Screen.HISTORY
                                NavTab.PROFILE -> Screen.PROFILE
                            }
                        },
                        modifier = modifier
                    )
                }

                // Daily Limit Screen
                Screen.DAILY_LIMIT -> {
                    DailyLimitScreen(
                        onReadTodayReport = { currentScreen = Screen.SESSION_REPORT },
                        modifier = modifier
                    )
                }
            }
        }
    }
}
