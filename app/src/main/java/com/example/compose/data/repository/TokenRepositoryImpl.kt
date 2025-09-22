package com.example.compose.data.repository

import android.content.Context
import com.example.compose.domain.repository.TokenRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class TokenRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : TokenRepository {

    private val prefs = context.getSharedPreferences("reddit_prefs", Context.MODE_PRIVATE)

    override fun saveToken(token: String) {
        prefs.edit().putString("access_token" , token).apply()
    }

    override fun getToken(): String? {
        return prefs.getString("access_token" , null)
    }

    override fun clearToken() {
        prefs.edit().remove("access_token").apply()
    }
}