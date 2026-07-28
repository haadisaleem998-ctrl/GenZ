package com.example.services.firebase

import android.content.Context
import android.os.Bundle
import android.util.Log
import com.google.firebase.analytics.FirebaseAnalytics

object AnalyticsManager {
    private var firebaseAnalytics: FirebaseAnalytics? = null

    fun init(context: Context) {
        try {
            firebaseAnalytics = FirebaseAnalytics.getInstance(context)
            Log.d("AnalyticsManager", "Firebase Analytics initialized successfully.")
        } catch (e: Exception) {
            Log.e("AnalyticsManager", "Analytics initialization fallback: ${e.localizedMessage}")
        }
    }

    fun logEvent(eventName: String, params: Map<String, String> = emptyMap()) {
        try {
            val bundle = Bundle().apply {
                params.forEach { (key, value) -> putString(key, value) }
            }
            firebaseAnalytics?.logEvent(eventName, bundle)
            Log.d("AnalyticsManager", "Logged Event: $eventName -> $params")
        } catch (e: Exception) {
            Log.w("AnalyticsManager", "Event log fallback: ${e.localizedMessage}")
        }
    }

    fun logLogin(method: String, role: String) {
        logEvent(FirebaseAnalytics.Event.LOGIN, mapOf("method" to method, "role" to role))
    }

    fun logSignUp(method: String, role: String) {
        logEvent(FirebaseAnalytics.Event.SIGN_UP, mapOf("method" to method, "role" to role))
    }

    fun logScreenView(screenName: String) {
        logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, mapOf(FirebaseAnalytics.Param.SCREEN_NAME to screenName))
    }

    fun logBookOpened(bookId: String, title: String) {
        logEvent("book_opened", mapOf("book_id" to bookId, "book_title" to title))
    }

    fun logAiInteraction(action: String) {
        logEvent("ai_tutor_interaction", mapOf("action" to action))
    }
}
