package com.example.aitutorapp.presentation.scenarios

import com.example.aitutorapp.domain.model.Scenario

sealed interface ScenariosUiState {
    data object Loading : ScenariosUiState
    data class Success(val scenarios: List<Scenario>) : ScenariosUiState
    data class Error(val message: String) : ScenariosUiState
}
