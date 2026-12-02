package com.example.aitutorapp.feature.auth.data.mapper

import com.example.aitutorapp.feature.auth.data.model.ProfileDto
import com.example.aitutorapp.feature.auth.domain.model.CefrLevel
import com.example.aitutorapp.feature.auth.domain.model.Goal
import com.example.aitutorapp.feature.auth.domain.model.UserProfile

fun ProfileDto.toDomain(): UserProfile = UserProfile(
    id = id,
    email = email,
    isGuest = isGuest,
    displayName = displayName,
    roleTitle = roleTitle,
    goal = when (goal) {
        "interviews" -> Goal.INTERVIEWS
        "meetings" -> Goal.MEETINGS
        "general_confidence" -> Goal.GENERAL_CONFIDENCE
        else -> null
    },
    cefrLevel = cefrLevel?.let { value ->
        CefrLevel.entries.firstOrNull { it.name == value }
    },
    preferredVoice = preferredVoice,
    accentOverride = accentOverride,
    timezone = timezone,
    consentVersion = consentVersion,
    createdAt = createdAt
)
