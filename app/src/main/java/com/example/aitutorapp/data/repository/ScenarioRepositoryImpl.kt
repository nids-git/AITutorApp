package com.example.aitutorapp.data.repository

import com.example.aitutorapp.data.mapper.toDomain
import com.example.aitutorapp.data.remote.ScenariosApi
import com.example.aitutorapp.domain.model.Scenario
import com.example.aitutorapp.domain.repository.ScenarioRepository
import javax.inject.Inject

class ScenarioRepositoryImpl @Inject constructor(
    private val scenariosApi: ScenariosApi
) : ScenarioRepository {
    override suspend fun getScenarios(): List<Scenario> =
        scenariosApi.getScenarios().items.map { it.toDomain() }
}
