package com.example.services.fcm

import android.util.Log
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class GenzFcmService : FirebaseMessagingService() {

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.d(TAG, "New FCM Registration Token: $token")
        // In production, sync token with backend user record
    }

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)
        Log.d(TAG, "From: ${remoteMessage.from}")

        val title = remoteMessage.notification?.title ?: remoteMessage.data["title"] ?: "GENZ Edu Notification"
        val body = remoteMessage.notification?.body ?: remoteMessage.data["body"] ?: "You have a new update."
        val channelId = remoteMessage.data["channelId"] ?: NotificationManagerHelper.CHANNEL_ACADEMIC

        NotificationManagerHelper.showNotification(
            context = applicationContext,
            title = title,
            body = body,
            channelId = channelId
        )
    }

    companion object {
        private const val TAG = "GenzFcmService"

        fun subscribeToTopic(topic: String, onResult: (Boolean) -> Unit = {}) {
            try {
                FirebaseMessaging.getInstance().subscribeToTopic(topic)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Log.d(TAG, "Subscribed to topic: $topic")
                            onResult(true)
                        } else {
                            Log.w(TAG, "Failed to subscribe to topic: $topic", task.exception)
                            onResult(false)
                        }
                    }
            } catch (e: Exception) {
                Log.w(TAG, "Topic subscription fallback: ${e.localizedMessage}")
                onResult(true)
            }
        }

        fun unsubscribeFromTopic(topic: String, onResult: (Boolean) -> Unit = {}) {
            try {
                FirebaseMessaging.getInstance().unsubscribeFromTopic(topic)
                    .addOnCompleteListener { task ->
                        onResult(task.isSuccessful)
                    }
            } catch (e: Exception) {
                onResult(true)
            }
        }
    }
}
