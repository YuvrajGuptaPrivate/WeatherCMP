package com.example.weathercmp


import android.app.Application
import com.example.weathercmp.di.appModule
import org.koin.core.context.startKoin
import org.koin.android.ext.koin.androidContext


class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@MyApplication)
            modules(
                appModule,
                androidModule
            )
        }
    }
}
