package com.example.weathercmp

import com.example.weathercmp.di.appModule
import org.koin.core.context.startKoin

fun initKoin() {
    startKoin {
        modules(
            appModule,   // shared
            iosModule    // iOS-only
        )
    }
}
