package com.example.compose.presentation.reddit

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.compose.data.RedditPost
import com.example.compose.domain.useCases.ClearTokenUseCase
import com.example.compose.domain.useCases.GetTokenUseCase
import com.example.compose.domain.useCases.LoadCommentsUseCase
import com.example.compose.domain.useCases.LoadPostUseCase
import com.example.compose.domain.useCases.SaveTokenUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RedditViewModel(
    private val clearTokenUseCase: ClearTokenUseCase,
    private val getTokenUseCase: GetTokenUseCase,
    private val saveTokenUseCase: SaveTokenUseCase,
    private val loadPostUseCase: LoadPostUseCase,
) : ViewModel() {

    private val _posts = MutableStateFlow<List<RedditPost>>(emptyList())
    val posts: StateFlow<List<RedditPost>> = _posts

    private val _hasToken = MutableStateFlow(getTokenUseCase() != null)
    val hasToken: StateFlow<Boolean> = _hasToken


    fun onTokenReceived(token: String) {
        saveTokenUseCase(token)
        _hasToken.value = true
    }

    fun logout() {
        clearTokenUseCase()
        _hasToken.value = false
    }



    fun loadPosts(subreddit: String = "kotlin") {
        viewModelScope.launch {
            try {
                val posts = loadPostUseCase.invoke(subreddit)
                _posts.value = posts
            } catch (e: Exception) {
                Log.d("RedditViewModel", "Exception: ${e.message}", e)
                _posts.value = emptyList()
            }
        }
    }
}