package com.example.archflow.auth

import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthViewModel : ViewModel() {
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    private val _uiState = MutableStateFlow<AuthState>(
        if (auth.currentUser != null) AuthState.Authenticated else AuthState.Unauthenticated
    )
    val uiState: StateFlow<AuthState> = _uiState.asStateFlow()

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _uiState.value = AuthState.Error("E-mail e senha não podem estar vazios.")
            return
        }

        _uiState.value = AuthState.Loading
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    _uiState.value = AuthState.Authenticated
                } else {
                    val errorMessage = task.exception?.localizedMessage ?: "Erro ao realizar login."
                    _uiState.value = AuthState.Error(errorMessage)
                }
            }
    }

    fun signup(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _uiState.value = AuthState.Error("E-mail e senha não podem estar vazios.")
            return
        }

        if (password.length < 6) {
            _uiState.value = AuthState.Error("A senha deve conter no mínimo 6 caracteres.")
            return
        }

        _uiState.value = AuthState.Loading
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    _uiState.value = AuthState.Authenticated
                } else {
                    val errorMessage = task.exception?.localizedMessage ?: "Erro ao criar conta."
                    _uiState.value = AuthState.Error(errorMessage)
                }
            }
    }

    fun signOut() {
        auth.signOut()
        _uiState.value = AuthState.Unauthenticated
    }
}
