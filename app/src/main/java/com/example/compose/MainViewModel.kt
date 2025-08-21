package com.example.compose

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.compose.ui.theme.AuthState
import com.vk.id.AccessToken
import com.vk.id.VKID
import com.vk.id.VKIDAuthFail
import com.vk.id.auth.VKIDAuthCallback
import kotlinx.coroutines.launch


class MainViewModel : ViewModel() {
    private val _authState = MutableLiveData<AuthState>(AuthState.Initial)
    val authState: LiveData<AuthState> = _authState

    fun onAuthSuccess(token: AccessToken) {
        _authState.value = AuthState.Auth
    }

    fun onAuthFail(fail: VKIDAuthFail) {
        _authState.value = AuthState.NotAuth
    }
}
