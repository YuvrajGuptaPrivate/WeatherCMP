package com.example.weathercmp.di

import WeatherRepository
import com.example.weathercmp.WeatherViewModel
import org.koin.dsl.module

val appModule = module {
    single { WeatherRepository(get()) }

    factory { WeatherViewModel(get()) }
}

