package com.example.yenimobiluygulama.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yenimobiluygulama.data.api.RobotDto
import com.example.yenimobiluygulama.data.repository.MutfagimRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class RobotUiState {
    object Loading : RobotUiState()
    data class Success(val robots: List<RobotDto>) : RobotUiState()
    data class Error(val message: String) : RobotUiState()
}

class RobotViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<RobotUiState>(RobotUiState.Loading)
    val uiState: StateFlow<RobotUiState> = _uiState.asStateFlow()

    init {
        loadRobotlar()
    }

    fun loadRobotlar() {
        viewModelScope.launch {
            _uiState.value = RobotUiState.Loading
            MutfagimRepository.getRobotlar().fold(
                onSuccess = { robots ->
                    _uiState.value = RobotUiState.Success(robots)
                },
                onFailure = { error ->
                    _uiState.value = RobotUiState.Error(error.message ?: "Bağlantı hatası")
                }
            )
        }
    }

    fun activeRobot(): RobotDto? =
        (uiState.value as? RobotUiState.Success)?.robots?.firstOrNull { it.aktiflik }
}
