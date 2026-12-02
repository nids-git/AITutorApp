package com.example.aitutorapp.domain.repository

import com.example.aitutorapp.domain.model.Scenario

interface ScenarioRepository {
    suspend fun getScenarios(): List<Scenario>
}
