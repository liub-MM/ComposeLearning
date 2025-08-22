package com.example.compose.presentation.main

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.vk.id.AccessToken
import com.vk.id.VKIDAuthFail
import com.vk.id.storage.InternalVKIDEncryptedSharedPreferencesStorage


class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val _authState = MutableLiveData<AuthState>(AuthState.Initial)
    val authState: LiveData<AuthState> = _authState
    val storage = InternalVKIDEncryptedSharedPreferencesStorage(application)
    private val gson = Gson()

    companion object {
        private const val TOKEN_KEY = "vkid_token"
        private const val MILLIS_CUTOFF = 1_000_000_000_000L
    }

    init {
        val json = storage.getString(TOKEN_KEY)
        if (json != null) {
            val token = gson.fromJson(json, AccessToken::class.java)
            Log.d("MAin", "Token: ${token.token.toString()}")
            if (token != null && !token.isExpired()) {
                _authState.value = AuthState.Auth
            } else {
                _authState.value = AuthState.NotAuth
            }
        } else {
            _authState.value = AuthState.NotAuth
        }
    }

    fun AccessToken.expiresAtMillis(): Long {
        val t = this.expireTime
        return if (t < MILLIS_CUTOFF) t * 1000 else t
    }

    fun AccessToken.isExpired(leewaySeconds: Long = 30): Boolean {
        val now = System.currentTimeMillis()
        return now >= (expiresAtMillis() - leewaySeconds * 1000)
    }

    fun onAuthSuccess(token: AccessToken) {
        val json = gson.toJson(token)
        storage.set(TOKEN_KEY, json)
        _authState.value = AuthState.Auth
    }

    fun onAuthFail(fail: VKIDAuthFail) {
        storage.set(TOKEN_KEY, null)
        _authState.value = AuthState.NotAuth
    }

}
