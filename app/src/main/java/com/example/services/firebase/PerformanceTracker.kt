package com.example.services.firebase

import android.content.Context
import android.util.Log

object PerformanceTracker {

    fun logAppStartup(context: Context) {
        Log.d("PerformanceTracker", "App startup logged")
    }

    fun startTrace(traceName: String): Any? {
        Log.d("PerformanceTracker", "Started Trace: $traceName")
        return traceName
    }

    fun stopTrace(trace: Any?) {
        Log.d("PerformanceTracker", "Stopped Trace: $trace")
    }

    inline fun <T> traceExecution(traceName: String, block: () -> T): T {
        startTrace(traceName)
        try {
            return block()
        } finally {
            stopTrace(traceName)
        }
    }
}
