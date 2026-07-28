package com.example.services.fcm

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.R

object NotificationManagerHelper {
    const val CHANNEL_ACADEMIC = "genz_academic_alerts"
    const val CHANNEL_ANNOUNCEMENTS = "genz_announcements"
    const val CHANNEL_AI_INSIGHTS = "genz_ai_insights"

    fun createNotificationChannels(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val academicChannel = NotificationChannel(
                CHANNEL_ACADEMIC,
                "Academic Alerts",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notifications for homework, assignment grades, and exam reminders"
            }

            val announcementsChannel = NotificationChannel(
                CHANNEL_ANNOUNCEMENTS,
                "School Announcements",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "General school and campus announcements"
            }

            val aiInsightsChannel = NotificationChannel(
                CHANNEL_AI_INSIGHTS,
                "AI Mentor Insights",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Personalized study tips and streak milestone alerts"
            }

            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannels(
                listOf(academicChannel, announcementsChannel, aiInsightsChannel)
            )
        }
    }

    fun showNotification(
        context: Context,
        title: String,
        body: String,
        channelId: String = CHANNEL_ACADEMIC
    ) {
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(title)
            .setContentText(body)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        notificationManager.notify(System.currentTimeMillis().toInt(), builder.build())
    }
}
