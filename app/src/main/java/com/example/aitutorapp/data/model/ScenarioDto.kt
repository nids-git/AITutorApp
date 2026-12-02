package com.example.aitutorapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class ScenarioListDto(
    val items: List<ScenarioDto>
)

@Serializable
data class ScenarioDto(
    val id: String,
    val slug: String,
    val title: String,
    val tutorRole: String,
    val userRole: String,
    val setupText: String,
    val goal: String,
    val minLevel: String,
    val maxLevel: String
)
