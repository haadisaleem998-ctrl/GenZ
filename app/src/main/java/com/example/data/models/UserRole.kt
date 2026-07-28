package com.example.data.models

enum class UserRole(
    val title: String,
    val description: String,
    val isEnterprise: Boolean = false
) {
    STUDENT(
        title = "Student",
        description = "Access personalized AI tutoring, interactive reader & study tools"
    ),
    TEACHER(
        title = "Teacher",
        description = "Manage classes, track student progress, and assign AI assessments"
    ),
    PARENT(
        title = "Parent",
        description = "Monitor children's study goals, streaks, and AI performance reports"
    ),
    SCHOOL_ADMIN(
        title = "School Admin",
        description = "Manage school-wide benchmarks, staff workloads, and curriculum",
        isEnterprise = true
    ),
    ACADEMY_ADMIN(
        title = "Academy Admin",
        description = "Enterprise academy analytics, subscription tiers, and multi-branch management",
        isEnterprise = true
    ),
    SUPER_ADMIN(
        title = "Super Admin",
        description = "System-wide governance, global AI model configuration, and audit logs",
        isEnterprise = true
    );

    companion object {
        fun fromString(roleStr: String?): UserRole {
            if (roleStr == null) return STUDENT
            return values().firstOrNull { it.name.equals(roleStr, ignoreCase = true) } ?: STUDENT
        }
    }
}
