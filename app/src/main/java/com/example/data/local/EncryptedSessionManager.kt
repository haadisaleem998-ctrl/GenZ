package com.example.data.local

import android.content.Context
import android.content.SharedPreferences

class EncryptedSessionManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("genz_edu_secure_prefs", Context.MODE_PRIVATE)

    fun saveRememberMe(remember: Boolean) {
        prefs.edit().putBoolean(KEY_REMEMBER_ME, remember).apply()
    }

    fun isRememberMeEnabled(): Boolean {
        return prefs.getBoolean(KEY_REMEMBER_ME, true)
    }

    fun saveActiveRole(roleName: String) {
        prefs.edit().putString(KEY_ACTIVE_ROLE, roleName).apply()
    }

    fun getActiveRole(): String {
        return prefs.getString(KEY_ACTIVE_ROLE, "STUDENT") ?: "STUDENT"
    }

    fun clear() {
        prefs.edit().clear().apply()
    }

    companion object {
        private const val KEY_REMEMBER_ME = "remember_me"
        private const val KEY_ACTIVE_ROLE = "active_role"
    }
}
