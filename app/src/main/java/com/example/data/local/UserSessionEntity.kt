package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_sessions")
data class UserSessionEntity(
    @PrimaryKey val uid: String,
    val email: String,
    val displayName: String,
    val roleName: String,
    val token: String,
    val lastActiveTimestamp: Long = System.currentTimeMillis()
)
