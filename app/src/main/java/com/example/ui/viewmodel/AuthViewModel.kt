package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.models.AuthState
import com.example.data.models.UserProfile
import com.example.data.models.UserRole
import com.example.data.repository.AuthRepository
import com.example.data.repository.AuthRepositoryImpl
import com.example.services.firebase.AnalyticsManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val authRepository: AuthRepository = AuthRepositoryImpl(application)

    val authState: StateFlow<AuthState> = authRepository.getAuthState()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = AuthState.Idle
        )

    fun login(email: String, pass: String, rememberMe: Boolean) {
        viewModelScope.launch {
            authRepository.loginWithEmail(email, pass, rememberMe)
        }
    }

    fun register(name: String, email: String, pass: String, role: UserRole) {
        viewModelScope.launch {
            authRepository.registerUser(name, email, pass, role)
        }
    }

    fun sendPasswordReset(email: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val res = authRepository.sendPasswordResetEmail(email)
            onResult(res.isSuccess)
        }
    }

    fun verifyOtp(phone: String, otp: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val res = authRepository.verifyPhoneOtp(phone, otp)
            onResult(res.isSuccess)
        }
    }

    fun googleSignIn(idToken: String) {
        viewModelScope.launch {
            authRepository.googleSignIn(idToken)
        }
    }

    fun switchRole(newRole: UserRole) {
        viewModelScope.launch {
            authRepository.switchActiveRole(newRole)
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
        }
    }
}
