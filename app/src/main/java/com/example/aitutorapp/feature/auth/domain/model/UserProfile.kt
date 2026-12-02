package com.example.aitutorapp.feature.auth.domain.model

data class UserProfile(
    val id: String,
    val email: String?,
    val isGuest: Boolean,
    val displayName: String?,
    val roleTitle: String?,
    val goal: Goal?,
    val cefrLevel: CefrLevel?,
    val preferredVoice: String?,
    val accentOverride: String?,
    val timezone: String,
    val consentVersion: String?,
    val createdAt: String
)

enum class Goal {
    INTERVIEWS,
    MEETINGS,
    GENERAL_CONFIDENCE
}

enum class CefrLevel {
    A2,
    B1,
    B2,
    C1
}
