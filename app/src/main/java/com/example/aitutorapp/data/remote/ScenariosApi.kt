package com.example.aitutorapp.data.remote

import com.example.aitutorapp.data.model.ScenarioListDto
import retrofit2.http.GET

interface ScenariosApi {
    @GET("scenarios")
    suspend fun getScenarios(): ScenarioListDto
}
