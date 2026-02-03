package com.example.weathercmp

import com.example.weathercmp.networks.NetworkChecker
import org.koin.dsl.module

val iosModule = module {
    single { NetworkChecker() }
}