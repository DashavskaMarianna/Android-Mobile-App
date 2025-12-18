package com.example.lab_8.ui.features.rockets

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import domain.model.Rocket
import com.example.lab_8.domain.usecase.GetRocketsUseCase
import domain.usecase.RefreshDataUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

data class RocketsState(
    val items: List<Rocket> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null
)

class RocketsViewModel(
    private val getRockets: GetRocketsUseCase,
    private val refresh: RefreshDataUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(RocketsState())
    val state: StateFlow<RocketsState> = _state

    init {
        observe()
        load()
    }

    private fun observe() {
        viewModelScope.launch {
            getRockets()
                .catch { e ->
                    _state.value = _state.value.copy(error = e.message)
                }
                .collectLatest { list ->
                    _state.value = _state.value.copy(items = list, error = null)
                }
        }
    }


    fun load() {
        viewModelScope.launch {
            _state.value = _state.value.copy(loading = true, error = null)
            runCatching { refresh.rockets() }
                .onFailure { e -> _state.value = _state.value.copy(error = e.message) }
            _state.value = _state.value.copy(loading = false)
        }
    }
}
