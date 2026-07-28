package com.example.services.firebase

import android.content.Context
import android.util.Log
import com.example.BuildConfig
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory

object AppCheckInitializer {
    fun init(context: Context) {
        try {
            val firebaseAppCheck = FirebaseAppCheck.getInstance()
            if (BuildConfig.DEBUG) {
                firebaseAppCheck.installAppCheckProviderFactory(
                    DebugAppCheckProviderFactory.getInstance()
                )
                Log.d("AppCheckInitializer", "Firebase App Check initialized with Debug Provider.")
            } else {
                firebaseAppCheck.installAppCheckProviderFactory(
                    PlayIntegrityAppCheckProviderFactory.getInstance()
                )
                Log.d("AppCheckInitializer", "Firebase App Check initialized with Play Integrity Provider.")
            }
        } catch (e: Exception) {
            Log.w("AppCheckInitializer", "Firebase App Check initialization fallback: ${e.localizedMessage}")
        }
    }
}
