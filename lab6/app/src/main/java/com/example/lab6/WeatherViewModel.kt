package com.example.lab6

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class DayForecast(
    val date: String,
    val items: List<ForecastItem>
)

sealed interface WeatherUiState {
    data object Idle : WeatherUiState
    data object Loading : WeatherUiState
    data class Success(
        val cityName: String,
        val days: List<DayForecast>
    ) : WeatherUiState
    data class Error(val message: String) : WeatherUiState
}

class WeatherViewModel(
    private val repo: WeatherRepository = WeatherRepository()
) : ViewModel() {

    private val _state = MutableStateFlow<WeatherUiState>(WeatherUiState.Idle)
    val state: StateFlow<WeatherUiState> = _state

    private val dayFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    fun search(city: String, apiKey: String) {
        if (city.isBlank()) return

        viewModelScope.launch {
            _state.value = WeatherUiState.Loading
            try {
                val resp = repo.loadForecast(city, apiKey)

                val grouped = resp.list.groupBy { item ->
                    dayFormat.format(Date(item.dt * 1000))
                }.map { (date, items) ->
                    DayForecast(date, items)
                }.sortedBy { it.date }

                _state.value = WeatherUiState.Success(
                    cityName = "${resp.city.name}, ${resp.city.country}",
                    days = grouped
                )
            } catch (e: Exception) {
                _state.value = WeatherUiState.Error(
                    e.message ?: "Помилка завантаження"
                )
            }
        }
    }
}
