package com.example.compose.presentation.main

sealed class AuthState {

    object Initial : AuthState()
    object Auth : AuthState()
    object NotAuth : AuthState()
}