package com.example

import android.app.Application
import android.util.Log
import com.example.services.firebase.AnalyticsManager
import com.example.services.firebase.AppCheckInitializer
import com.example.services.firebase.CrashlyticsManager
import com.example.services.firebase.PerformanceTracker
import com.example.services.fcm.NotificationManagerHelper
import com.google.firebase.FirebaseApp

class GenzEduApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "Initializing GENZ Edu Application...")

        // Explicitly initialize FirebaseApp
        try {
            FirebaseApp.initializeApp(this)
            Log.d(TAG, "FirebaseApp initialized successfully.")
        } catch (e: Exception) {
            Log.e(TAG, "FirebaseApp initialization exception: ${e.localizedMessage}")
        }

        // Initialize Analytics
        AnalyticsManager.init(this)

        // Initialize Firebase App Check safely
        AppCheckInitializer.init(this)

        // Initialize Notification Channels for FCM
        NotificationManagerHelper.createNotificationChannels(this)

        // Log Cold Start in Performance Tracker
        PerformanceTracker.logAppStartup(this)

        // Set Crashlytics initial build metadata
        CrashlyticsManager.setCustomKey("app_version", BuildConfig.VERSION_NAME)
        CrashlyticsManager.setCustomKey("build_type", BuildConfig.BUILD_TYPE)
        CrashlyticsManager.log("GENZ Edu Application started successfully.")
    }

    companion object {
        private const val TAG = "GenzEduApplication"
    }
}
