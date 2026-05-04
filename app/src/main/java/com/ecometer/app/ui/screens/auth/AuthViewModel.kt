package com.ecometer.app.ui.screens.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

data class AuthUiState(
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val name: String = "",
    val mobile: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false,
    val resetEmailSent: Boolean = false
)

class AuthViewModel : ViewModel() {
    var uiState by mutableStateOf(AuthUiState())
        private set

    private val auth: FirebaseAuth? = try {
        FirebaseAuth.getInstance()
    } catch (e: Exception) {
        null
    }

    fun updateEmail(email: String) {
        uiState = uiState.copy(email = email, error = null)
    }

    fun updatePassword(password: String) {
        uiState = uiState.copy(password = password, error = null)
    }

    fun updateConfirmPassword(password: String) {
        uiState = uiState.copy(confirmPassword = password, error = null)
    }

    fun updateName(name: String) {
        uiState = uiState.copy(name = name, error = null)
    }

    fun updateMobile(mobile: String) {
        uiState = uiState.copy(mobile = mobile, error = null)
    }

    fun clearError() {
        uiState = uiState.copy(error = null)
    }

    fun login() {
        if (!validateLogin()) return
        if (auth == null) {
            // Demo mode: skip Firebase, proceed directly
            uiState = uiState.copy(isSuccess = true)
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            try {
                auth.signInWithEmailAndPassword(uiState.email.trim(), uiState.password).await()
                uiState = uiState.copy(isLoading = false, isSuccess = true)
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    error = getAuthErrorMessage(e)
                )
            }
        }
    }

    fun signUp() {
        if (!validateSignUp()) return
        if (auth == null) {
            uiState = uiState.copy(isSuccess = true)
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            try {
                auth.createUserWithEmailAndPassword(uiState.email.trim(), uiState.password).await()
                uiState = uiState.copy(isLoading = false, isSuccess = true)
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    error = getAuthErrorMessage(e)
                )
            }
        }
    }

    fun resetPassword() {
        if (uiState.email.isBlank()) {
            uiState = uiState.copy(error = "Please enter your email address")
            return
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(uiState.email.trim()).matches()) {
            uiState = uiState.copy(error = "Please enter a valid email address")
            return
        }

        if (auth == null) {
            uiState = uiState.copy(resetEmailSent = true)
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            try {
                auth.sendPasswordResetEmail(uiState.email.trim()).await()
                uiState = uiState.copy(isLoading = false, resetEmailSent = true)
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    error = getAuthErrorMessage(e)
                )
            }
        }
    }

    private fun validateLogin(): Boolean {
        if (uiState.email.isBlank()) {
            uiState = uiState.copy(error = "Please enter your email")
            return false
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(uiState.email.trim()).matches()) {
            uiState = uiState.copy(error = "Please enter a valid email address")
            return false
        }
        if (uiState.password.length < 6) {
            uiState = uiState.copy(error = "Password must be at least 6 characters")
            return false
        }
        return true
    }

    private fun validateSignUp(): Boolean {
        if (uiState.name.isBlank()) {
            uiState = uiState.copy(error = "Please enter your full name")
            return false
        }
        if (uiState.email.isBlank()) {
            uiState = uiState.copy(error = "Please enter your email")
            return false
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(uiState.email.trim()).matches()) {
            uiState = uiState.copy(error = "Please enter a valid email address")
            return false
        }
        if (uiState.mobile.isNotBlank() && uiState.mobile.length != 10) {
            uiState = uiState.copy(error = "Please enter a valid 10-digit mobile number")
            return false
        }
        if (uiState.password.length < 6) {
            uiState = uiState.copy(error = "Password must be at least 6 characters")
            return false
        }
        if (uiState.password != uiState.confirmPassword) {
            uiState = uiState.copy(error = "Passwords do not match")
            return false
        }
        return true
    }

    private fun getAuthErrorMessage(e: Exception): String {
        return when {
            e.message?.contains("email address is badly formatted") == true ->
                "Please enter a valid email address"
            e.message?.contains("no user record") == true ->
                "No account found with this email"
            e.message?.contains("password is invalid") == true ->
                "Incorrect password. Please try again"
            e.message?.contains("email address is already in use") == true ->
                "An account with this email already exists"
            e.message?.contains("network error") == true ->
                "Network error. Please check your internet connection"
            e.message?.contains("too many requests") == true ->
                "Too many attempts. Please try again later"
            else -> e.message ?: "Something went wrong. Please try again"
        }
    }
}
