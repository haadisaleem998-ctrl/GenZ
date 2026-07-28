package com.example.data.repository

import com.example.data.models.AuthState
import com.example.data.models.UserRole
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun getAuthState(): Flow<AuthState>
    suspend fun loginWithEmail(email: String, pass: String, rememberMe: Boolean = true): Result<Unit>
    suspend fun registerUser(name: String, email: String, pass: String, role: UserRole): Result<Unit>
    suspend fun sendPasswordResetEmail(email: String): Result<Unit>
    suspend fun verifyPhoneOtp(phoneNumber: String, otpCode: String): Result<Unit>
    suspend fun googleSignIn(idToken: String): Result<Unit>
    suspend fun switchActiveRole(newRole: UserRole): Result<Unit>
    suspend fun logout()
}
