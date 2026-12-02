package com.example.aitutorapp.data.mapper

import com.example.aitutorapp.data.model.ScenarioDto
import com.example.aitutorapp.domain.model.Scenario

fun ScenarioDto.toDomain(): Scenario = Scenario(
    id = id,
    slug = slug,
    title = title,
    tutorRole = tutorRole,
    userRole = userRole,
    setupText = setupText,
    goal = goal,
    minLevel = minLevel,
    maxLevel = maxLevel
)
