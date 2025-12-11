package com.example.lab6

import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    // 5 day / 3 hour forecast (free tier)
    @GET("data/2.5/forecast")
    suspend fun getForecast(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric",
        @Query("lang") lang: String = "uk"
    ): ForecastResponse
}
