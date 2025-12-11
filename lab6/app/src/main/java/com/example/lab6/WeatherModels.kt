package com.example.lab6

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ForecastResponse(
    val list: List<ForecastItem>,
    val city: CityInfo
)

@Serializable
data class CityInfo(
    val name: String,
    val country: String
)

@Serializable
data class ForecastItem(
    val dt: Long,
    val main: MainInfo,
    val weather: List<WeatherInfo>,
    @SerialName("dt_txt") val dtTxt: String
)

@Serializable
data class MainInfo(
    val temp: Double,
    @SerialName("temp_min") val tempMin: Double,
    @SerialName("temp_max") val tempMax: Double
)

@Serializable
data class WeatherInfo(
    val description: String,
    val icon: String
)
