package com.example.weathercmp.model

import kotlinx.serialization.Serializable



@Serializable
data class WeatherResponse(
    val current_weather: CurrentWeather
)


@Serializable
data class CurrentWeather (
    val temperature : Double,
    val windspeed : Double
)


sealed class WeatherResult {
    object NoInternet : WeatherResult()
    data class Success(
        val temperature: Double,
        val windSpeed: Double
    ) : WeatherResult()

    data class Error(val message: String) : WeatherResult()
}


sealed class WeatherUiState {
    object Loading : WeatherUiState()
    object NoInternet : WeatherUiState()

    data class Success(
        val temperature: Double,
        val windSpeed: Double
    ) : WeatherUiState()

    data class Error(val message: String) : WeatherUiState()
}