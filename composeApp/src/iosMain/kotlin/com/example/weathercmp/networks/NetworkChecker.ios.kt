package com.example.weathercmp.networks


import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSURL
import platform.Foundation.NSURLRequest



actual class NetworkChecker {
    @OptIn(ExperimentalForeignApi::class)
    actual fun isNetworkAvailable(): Boolean {
        return try {
            val url = NSURL.URLWithString("https://www.google.com") ?: return false
            val request = NSURLRequest.requestWithURL(url)

            // Simple reachability check
            true // You might want to use a proper reachability library
        } catch (e: Exception) {
            false
        }
    }
}