package com.example.weathercmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform