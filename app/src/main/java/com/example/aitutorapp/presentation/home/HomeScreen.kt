package com.example.aitutorapp.presentation.home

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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aitutorapp.ui.components.BottomNavBar
import com.example.aitutorapp.ui.components.NavTab
import com.example.aitutorapp.ui.components.ScenarioCard
import com.example.aitutorapp.ui.theme.BackgroundCream
import com.example.aitutorapp.ui.theme.PillBadgeBg
import com.example.aitutorapp.ui.theme.TextPrimary
import com.example.aitutorapp.ui.theme.TextSecondary

@Composable
fun HomeScreen(
    onStartScenario: (String) -> Unit,
    onTabSelected: (NavTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = BackgroundCream,
        bottomBar = {
            BottomNavBar(
                selectedTab = NavTab.HOME,
                onTabSelected = onTabSelected
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Header Greeting + Daily Pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Hi there",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(PillBadgeBg)
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "7 min left today",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Recommended Scenario
            ScenarioCard(
                title = "Weekly standup update",
                description = "You are the engineer. Mira is your manager, and she has follow-up questions.",
                metaText = "10 min · Intermediate",
                onStartClick = { onStartScenario("Weekly standup update") },
                onJustTalkClick = { onStartScenario("Just talk") },
                isRecommended = true
            )

            Spacer(modifier = Modifier.height(24.dp))

            // More Scenarios Section
            Text(
                text = "More scenarios",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(12.dp))

            ScenarioCard(
                title = "Client status call",
                description = "Report a 2-day delay",
                onStartClick = { onStartScenario("Client status call") }
            )

            Spacer(modifier = Modifier.height(12.dp))

            ScenarioCard(
                title = "Job interview",
                description = "Talk about your experience",
                onStartClick = { onStartScenario("Job interview") }
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
