package com.example.aitutorapp.domain.usecase

import com.example.aitutorapp.domain.model.Scenario
import com.example.aitutorapp.domain.repository.ScenarioRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetScenariosUseCaseTest {
    @Test
    fun invokeReturnsScenariosFromRepository() = runTest {
        val scenarios = listOf(sampleScenario())
        val useCase = GetScenariosUseCase(FakeScenarioRepository(scenarios))

        assertEquals(scenarios, useCase())
    }

    private fun sampleScenario() = Scenario(
        id = "1",
        slug = "standup",
        title = "Weekly standup",
        tutorRole = "Manager",
        userRole = "Engineer",
        setupText = "Give an update.",
        goal = "Speak clearly.",
        minLevel = "A2",
        maxLevel = "B2"
    )

    private class FakeScenarioRepository(
        private val scenarios: List<Scenario>
    ) : ScenarioRepository {
        override suspend fun getScenarios(): List<Scenario> = scenarios
    }
}
