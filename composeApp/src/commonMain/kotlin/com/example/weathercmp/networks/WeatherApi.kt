package com.example.weathercmp.networks

import com.example.weathercmp.model.WeatherResponse
import io.ktor.client.call.body
import io.ktor.client.request.get

object WeatherApi {
    suspend fun fetchWeather(
        latitude : Double,
        longitude : Double
    ): WeatherResponse {

        val url = "https://api.open-meteo.com/v1/forecast" +
                "?latitude=$latitude" +
                "&longitude=$longitude" +
                "&current_weather=true"

        return HttpClientFactory.client
            .get(url)
            .body()

    }
}