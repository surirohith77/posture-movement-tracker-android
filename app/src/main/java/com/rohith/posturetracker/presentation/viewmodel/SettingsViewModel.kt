package com.rohith.posturetracker.presentation.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class SettingsState(
    val resolution: String = "1080p",
    val targetFps: Int = 30,
    val useGpu: Boolean = true,
    val sensitivity: Float = 0.5f,
    val alertIntervalMinutes: Int = 10,
    val notificationsEnabled: Boolean = true
)

@HiltViewModel
class SettingsViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(SettingsState())
    val state: StateFlow<SettingsState> = _state.asStateFlow()

    fun updateResolution(resolution: String) {
        _state.update { it.copy(resolution = resolution) }
    }

    fun updateTargetFps(fps: Int) {
        _state.update { it.copy(targetFps = fps) }
    }

    fun toggleGpu(enabled: Boolean) {
        _state.update { it.copy(useGpu = enabled) }
    }

    fun updateSensitivity(sensitivity: Float) {
        _state.update { it.copy(sensitivity = sensitivity) }
    }

    fun toggleNotifications(enabled: Boolean) {
        _state.update { it.copy(notificationsEnabled = enabled) }
    }
}
