package com.example.compose.ui.theme

sealed class AuthState {

    object Initial : AuthState()
    object Auth : AuthState()
    object NotAuth : AuthState()
}