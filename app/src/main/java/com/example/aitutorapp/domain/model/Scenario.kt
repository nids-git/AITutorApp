package com.example.aitutorapp.domain.model

data class Scenario(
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
