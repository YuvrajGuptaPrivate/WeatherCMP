package com.example.weathercmp

import WeatherRepository
import androidx.lifecycle.ViewModel
import com.example.weathercmp.model.WeatherResult
import com.example.weathercmp.model.WeatherUiState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val repository: WeatherRepository
): ViewModel() {

    private val viewModelScope =
        CoroutineScope(Dispatchers.Main + SupervisorJob())

    private val _uiState =
        MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)

    val uiState: StateFlow<WeatherUiState> = _uiState

    fun loadWeather() {
        _uiState.value = WeatherUiState.Loading

        viewModelScope.launch {
            when (val result = repository.getWeather()) {

                is WeatherResult.NoInternet -> {
                    _uiState.value = WeatherUiState.NoInternet
                }

                is WeatherResult.Success -> {
                    _uiState.value = WeatherUiState.Success(
                        temperature = result.temperature,
                        windSpeed = result.windSpeed
                    )
                }

                is WeatherResult.Error -> {
                    _uiState.value = WeatherUiState.Error(result.message)
                }
            }
        }
    }
}
