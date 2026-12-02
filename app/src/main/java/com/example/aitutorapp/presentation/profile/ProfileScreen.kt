package com.example.aitutorapp.presentation.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aitutorapp.ui.components.AITutorSecondaryButton
import com.example.aitutorapp.ui.components.AITutorTextButton
import com.example.aitutorapp.ui.components.BottomNavBar
import com.example.aitutorapp.ui.components.NavTab
import com.example.aitutorapp.ui.theme.AccentRed
import com.example.aitutorapp.ui.theme.BackgroundCream
import com.example.aitutorapp.ui.theme.BorderColor
import com.example.aitutorapp.ui.theme.ForestGreen
import com.example.aitutorapp.ui.theme.SageLight
import com.example.aitutorapp.ui.theme.SurfaceWhite
import com.example.aitutorapp.ui.theme.TextPrimary
import com.example.aitutorapp.ui.theme.TextSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(
    onSignInToSave: () -> Unit,
    onDeleteAccount: () -> Unit,
    onTabSelected: (NavTab) -> Unit,
    modifier: Modifier = Modifier
) {
    var name by remember { mutableStateOf("Your name") }
    var jobTitle by remember { mutableStateOf("Android developer") }

    val goalOptions = listOf("Meetings", "Interviews", "General confidence")
    var selectedGoals by remember { mutableStateOf(setOf("Meetings")) }

    val voiceOptions = listOf("Indian English", "American")
    var selectedVoice by remember { mutableStateOf("Indian English") }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = BackgroundCream,
        bottomBar = {
            BottomNavBar(
                selectedTab = NavTab.PROFILE,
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

            Text(
                text = "Profile",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Name field
            Text(
                text = "Name",
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(4.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = SurfaceWhite,
                    unfocusedContainerColor = SurfaceWhite,
                    focusedBorderColor = ForestGreen,
                    unfocusedBorderColor = BorderColor
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Job Title field
            Text(
                text = "Job title",
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(4.dp))

            OutlinedTextField(
                value = jobTitle,
                onValueChange = { jobTitle = it },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = SurfaceWhite,
                    unfocusedContainerColor = SurfaceWhite,
                    focusedBorderColor = ForestGreen,
                    unfocusedBorderColor = BorderColor
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Goals section
            Text(
                text = "My goal",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                goalOptions.forEach { goal ->
                    val isSelected = selectedGoals.contains(goal)
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedGoals = if (isSelected) {
                                selectedGoals - goal
                            } else {
                                selectedGoals + goal
                            }
                        },
                        label = { Text(goal, fontSize = 13.sp) },
                        shape = RoundedCornerShape(50),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = ForestGreen,
                            selectedLabelColor = SurfaceWhite,
                            containerColor = SurfaceWhite,
                            labelColor = TextPrimary
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isSelected,
                            borderColor = BorderColor,
                            selectedBorderColor = ForestGreen
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Mira's Voice section
            Text(
                text = "Mira's voice",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                voiceOptions.forEach { voice ->
                    val isSelected = selectedVoice == voice
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedVoice = voice },
                        label = { Text(voice, fontSize = 13.sp) },
                        shape = RoundedCornerShape(50),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = ForestGreen,
                            selectedLabelColor = SurfaceWhite,
                            containerColor = SurfaceWhite,
                            labelColor = TextPrimary
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isSelected,
                            borderColor = BorderColor,
                            selectedBorderColor = ForestGreen
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            AITutorSecondaryButton(
                text = "Sign in to save your progress",
                onClick = onSignInToSave,
                containerColor = SageLight
            )

            Spacer(modifier = Modifier.height(16.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AITutorTextButton(
                    text = "Delete account and all recordings",
                    onClick = onDeleteAccount,
                    color = AccentRed
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
