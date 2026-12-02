package com.example.aitutorapp.data.repository

import com.example.aitutorapp.domain.model.Scenario
import com.example.aitutorapp.domain.repository.ScenarioRepository
import javax.inject.Inject

class FakeScenarioRepository @Inject constructor() : ScenarioRepository {
    override suspend fun getScenarios(): List<Scenario> = listOf(
        Scenario(
            id = "scenario-weekly-standup",
            slug = "weekly-standup",
            title = "Weekly standup update",
            tutorRole = "Your manager",
            userRole = "Engineer",
            setupText = "Share what you worked on and respond to follow-up questions.",
            goal = "Give a clear, concise progress update.",
            minLevel = "A2",
            maxLevel = "C1"
        ),
        Scenario(
            id = "scenario-client-call",
            slug = "client-status-call",
            title = "Client status call",
            tutorRole = "Your client",
            userRole = "Project lead",
            setupText = "Explain a project delay and agree on next steps.",
            goal = "Explain a setback with confidence.",
            minLevel = "B1",
            maxLevel = "C1"
        ),
        Scenario(
            id = "scenario-interview",
            slug = "job-interview",
            title = "Job interview",
            tutorRole = "The interviewer",
            userRole = "Candidate",
            setupText = "Talk about your experience and strengths.",
            goal = "Answer interview questions naturally.",
            minLevel = "A2",
            maxLevel = "C1"
        )
    )
}
