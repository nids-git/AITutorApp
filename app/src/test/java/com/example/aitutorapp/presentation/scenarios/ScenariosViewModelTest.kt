package com.example.aitutorapp.presentation.scenarios

import com.example.aitutorapp.domain.model.Scenario
import com.example.aitutorapp.domain.repository.ScenarioRepository
import com.example.aitutorapp.domain.usecase.GetScenariosUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ScenariosViewModelTest {
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun loadPublishesSuccessState() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val expected = listOf(sampleScenario())
        val viewModel = ScenariosViewModel(GetScenariosUseCase(FakeScenarioRepository(expected)))

        advanceUntilIdle()

        assertEquals(ScenariosUiState.Success(expected), viewModel.uiState.value)
    }

    @Test
    fun loadPublishesErrorStateWhenRepositoryFails() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val viewModel = ScenariosViewModel(
            GetScenariosUseCase(FakeScenarioRepository(error = IllegalStateException("Offline")))
        )

        advanceUntilIdle()

        assertEquals(ScenariosUiState.Error("Offline"), viewModel.uiState.value)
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
        private val scenarios: List<Scenario> = emptyList(),
        private val error: Throwable? = null
    ) : ScenarioRepository {
        override suspend fun getScenarios(): List<Scenario> {
            error?.let { throw it }
            return scenarios
        }
    }
}
