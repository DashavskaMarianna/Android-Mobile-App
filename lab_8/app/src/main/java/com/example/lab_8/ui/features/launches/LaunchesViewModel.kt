package ui.features.launches

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import domain.model.Launch
import domain.usecase.GetLaunchesUseCase
import domain.usecase.RefreshDataUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class LaunchesState(
    val items: List<Launch> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null
)

class LaunchesViewModel(
    private val getLaunches: GetLaunchesUseCase,
    private val refresh: RefreshDataUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(LaunchesState())
    val state: StateFlow<LaunchesState> = _state.asStateFlow()

    init {
        observe()
        load()
    }

    private fun observe() {
        viewModelScope.launch {
            getLaunches()
                .onEach { launches -> _state.update { it.copy(items = launches) } }
                .catch { e -> _state.update { it.copy(error = e.message) } }
                .collect()
        }
    }

    fun load() {
        viewModelScope.launch {
            _state.update { it.copy(loading = true, error = null) }
            runCatching { refresh.launches() }
                .onFailure { e -> _state.update { it.copy(error = e.message) } }
            _state.update { it.copy(loading = false) }
        }
    }
}
