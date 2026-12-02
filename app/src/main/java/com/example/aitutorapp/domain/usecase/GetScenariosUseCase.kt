package com.example.aitutorapp.domain.usecase

import com.example.aitutorapp.domain.model.Scenario
import com.example.aitutorapp.domain.repository.ScenarioRepository
import javax.inject.Inject

class GetScenariosUseCase @Inject constructor(
    private val scenarioRepository: ScenarioRepository
) {
    suspend operator fun invoke(): List<Scenario> = scenarioRepository.getScenarios()
}
