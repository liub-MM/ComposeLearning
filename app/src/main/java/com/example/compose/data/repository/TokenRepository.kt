package com.example.compose.data.repository

import android.content.Context
import android.content.Context.MODE_PRIVATE

interface TokenRepository {
    fun saveToken(token: String)
    fun getToken(): String?
    fun clearToken()
}