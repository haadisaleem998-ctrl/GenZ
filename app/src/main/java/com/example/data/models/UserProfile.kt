package com.example.data.models

data class UserProfile(
    val uid: String = "",
    val email: String = "",
    val displayName: String = "",
    val photoUrl: String = "",
    val phoneNumber: String = "",
    val role: UserRole = UserRole.STUDENT,
    val streakDays: Int = 12,
    val totalXp: Int = 1450,
    val schoolOrOrganization: String = "St. Sterling Academy",
    val isEmailVerified: Boolean = true,
    val lastLoginTimestamp: Long = System.currentTimeMillis()
)
