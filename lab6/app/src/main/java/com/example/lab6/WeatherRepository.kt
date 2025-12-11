package com.example.lab6

class WeatherRepository(
    private val api: WeatherApi = NetworkModule.api
) {
    suspend fun loadForecast(city: String, apiKey: String): ForecastResponse {
        return api.getForecast(city, apiKey)
    }
}
