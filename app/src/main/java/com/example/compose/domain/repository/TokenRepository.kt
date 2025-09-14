package com.example.compose.domain.repository

interface TokenRepository {
    fun saveToken(token: String)
    fun getToken(): String?
    fun clearToken()
}