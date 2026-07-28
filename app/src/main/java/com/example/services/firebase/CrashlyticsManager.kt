package com.example.services.firebase

import android.util.Log

object CrashlyticsManager {

    fun setUserId(userId: String) {
        Log.d("CrashlyticsManager", "User ID set: $userId")
    }

    fun setCustomKey(key: String, value: String) {
        Log.d("CrashlyticsManager", "Custom key set: $key = $value")
    }

    fun log(message: String) {
        Log.d("CrashlyticsManager", "Log: $message")
    }

    fun recordException(throwable: Throwable) {
        Log.e("CrashlyticsManager", "Recorded non-fatal exception", throwable)
    }
}

