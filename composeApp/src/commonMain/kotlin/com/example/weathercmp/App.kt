package com.example.weathercmp



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

import com.example.weathercmp.model.WeatherUiState

import org.koin.mp.KoinPlatform.getKoin


@Composable
fun App() {


    MaterialTheme {

        WeatherScreenRoute()
    }
}


@Composable
fun WeatherScreen(
    uiState: WeatherUiState
) {
    when (uiState) {
        is WeatherUiState.Loading -> {
            CircularProgressIndicator(color = Color.White)
        }
        is WeatherUiState.NoInternet -> {
            Text("No Internet Connection", color = Color.White)
        }
        is WeatherUiState.Success -> {
            Column(
                modifier = Modifier
                    .background(Color.Black)
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("🌡 Temp: ${uiState.temperature}°C", color = Color.White)
                Text("🌬 Wind: ${uiState.windSpeed} km/h", color = Color.White)
            }
        }
        is WeatherUiState.Error -> {
            Text(uiState.message)
        }
    }
}


@Composable
fun WeatherScreenRoute() {
    val viewModel: WeatherViewModel = remember {
        getKoin().get()
    }
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadWeather()
    }

    WeatherScreen(uiState = state)
}


