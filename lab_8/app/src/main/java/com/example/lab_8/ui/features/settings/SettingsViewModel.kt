package com.example.lab_8.ui.features.settings

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class SettingsState(
    val autoRefresh: Boolean = true,
    val showAiHints: Boolean = true
)

class SettingsViewModel : ViewModel() {
    private val _state = MutableStateFlow(SettingsState())
    val state: StateFlow<SettingsState> = _state

    fun setAutoRefresh(v: Boolean) {
        _state.value = _state.value.copy(autoRefresh = v)
    }

    fun setShowAiHints(v: Boolean) {
        _state.value = _state.value.copy(showAiHints = v)
    }
}
