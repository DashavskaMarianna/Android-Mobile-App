package com.example.lab6

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    apiKey: String,
    vm: WeatherViewModel = viewModel()
) {
    val focusManager = LocalFocusManager.current
    val state by vm.state.collectAsState()
    var city by remember { mutableStateOf("") }

    val scrollState = rememberScrollState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Погода") }) }
    ) { paddings ->

        Column(
            modifier = Modifier
                .padding(paddings)
                .fillMaxSize()
                .verticalScroll(scrollState)   // <-- гарантований скрол
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            OutlinedTextField(
                value = city,
                onValueChange = { city = it },
                label = { Text("Введіть місто") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    focusManager.clearFocus()
                    vm.search(city, apiKey)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Показати прогноз")
            }

            when (val s = state) {

                WeatherUiState.Idle -> {
                    Text("Введіть місто та натисніть кнопку")
                }

                WeatherUiState.Loading -> {
                    CircularProgressIndicator()
                }

                is WeatherUiState.Error -> {
                    Text("Помилка: ${s.message}")
                }

                is WeatherUiState.Success -> {
                    Text(
                        text = s.cityName,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(Modifier.height(8.dp))

                    s.days.forEach { day ->
                        ForecastDayCard(day)
                    }

                    // щоб остання карточка не липла до низу
                    Spacer(Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
private fun ForecastDayCard(day: DayForecast) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(Modifier.padding(12.dp)) {

            Text(
                text = day.date,
                style = MaterialTheme.typography.titleMedium
            )

            val minTemp = day.items.minOf { it.main.tempMin }
            val maxTemp = day.items.maxOf { it.main.tempMax }
            val desc = day.items.firstOrNull()?.weather?.firstOrNull()?.description ?: "-"

            Text("Min: ${minTemp.toInt()}°C, Max: ${maxTemp.toInt()}°C")
            Text(desc)
        }
    }
}
