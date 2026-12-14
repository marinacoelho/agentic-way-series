package com.google.firebase.example.agenticway.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.example.agenticway.auth.AuthenticatedUser
import com.google.firebase.example.agenticway.auth.GoogleAuthClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * UI State for Firebase Authentication.
 */
data class AuthUiState(
    val currentUser: AuthenticatedUser? = null,
    val isSigningIn: Boolean = false,
    val errorMessage: String? = null
)

/**
 * ViewModel managing authentication state, Google Sign-In, and Sign-Out.
 */
class AuthViewModel(
    private val authClient: GoogleAuthClient = GoogleAuthClient()
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        AuthUiState(currentUser = authClient.currentUser)
    )
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            authClient.authStateFlow.collect { user ->
                _uiState.update { state ->
                    state.copy(
                        currentUser = user,
                        isSigningIn = false
                    )
                }
            }
        }
    }

    fun signInWithGoogle(activityContext: Context) {
        if (_uiState.value.isSigningIn) return

        _uiState.update { it.copy(isSigningIn = true, errorMessage = null) }

        viewModelScope.launch {
            val result = authClient.signInWithGoogle(activityContext)
            result.fold(
                onSuccess = { user ->
                    _uiState.update { state ->
                        state.copy(
                            currentUser = user ?: state.currentUser,
                            isSigningIn = false,
                            errorMessage = null
                        )
                    }
                },
                onFailure = { error ->
                    _uiState.update { state ->
                        state.copy(
                            isSigningIn = false,
                            errorMessage = error.localizedMessage ?: "Sign-in failed. Please try again."
                        )
                    }
                }
            )
        }
    }

    fun signOut(context: Context) {
        viewModelScope.launch {
            authClient.signOut(context)
            _uiState.update {
                AuthUiState(currentUser = null, isSigningIn = false, errorMessage = null)
            }
        }
    }
}
