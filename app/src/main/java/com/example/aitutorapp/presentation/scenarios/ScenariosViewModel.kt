package com.example.aitutorapp.presentation.scenarios

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aitutorapp.domain.usecase.GetScenariosUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class ScenariosViewModel @Inject constructor(
    private val getScenariosUseCase: GetScenariosUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<ScenariosUiState>(ScenariosUiState.Loading)
    val uiState: StateFlow<ScenariosUiState> = _uiState.asStateFlow()

    init {
        loadScenarios()
    }

    private fun loadScenarios() {
        viewModelScope.launch {
            _uiState.value = ScenariosUiState.Loading
            _uiState.value = try {
                ScenariosUiState.Success(getScenariosUseCase())
            } catch (exception: Exception) {
                if (exception is CancellationException) throw exception
                ScenariosUiState.Error(exception.message ?: "Could not load scenarios.")
            }
        }
    }
}
