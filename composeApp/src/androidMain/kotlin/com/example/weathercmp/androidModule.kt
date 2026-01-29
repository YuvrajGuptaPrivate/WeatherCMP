package com.example.weathercmp


import com.example.weathercmp.networks.NetworkChecker
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val androidModule = module {

    single { NetworkChecker(androidContext()) }
}
