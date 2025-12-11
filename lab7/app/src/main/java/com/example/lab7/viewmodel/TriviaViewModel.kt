package com.example.lab7.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab7.data.model.TriviaQuestion
import com.example.lab7.data.repository.TriviaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class TriviaUiState {
    object Idle : TriviaUiState()
    object Loading : TriviaUiState()
    data class Success(val questions: List<TriviaQuestion>) : TriviaUiState()
    data class Error(val message: String) : TriviaUiState()
}

class TriviaViewModel(
    private val repo: TriviaRepository = TriviaRepository()
) : ViewModel() {

    private val _state = MutableStateFlow<TriviaUiState>(TriviaUiState.Idle)
    val state: StateFlow<TriviaUiState> = _state

    // індекси питань, у яких показана відповідь
    private val _revealed = MutableStateFlow<Set<Int>>(emptySet())
    val revealed: StateFlow<Set<Int>> = _revealed

    fun load(topic: String) {
        _state.value = TriviaUiState.Loading
        _revealed.value = emptySet()

        viewModelScope.launch {
            try {
                val list = repo.getTrivia(topic, 5)
                _state.value = TriviaUiState.Success(list)
            } catch (e: Exception) {
                _state.value = TriviaUiState.Error(e.message ?: "Невідома помилка")
            }
        }
    }

    fun toggleReveal(index: Int) {
        val cur = _revealed.value.toMutableSet()
        if (cur.contains(index)) cur.remove(index) else cur.add(index)
        _revealed.value = cur
    }

    fun reset() {
        _state.value = TriviaUiState.Idle
        _revealed.value = emptySet()
    }

}
