package com.example.compose.presentation.reddit

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.compose.data.RedditPost
import com.example.compose.data.network.ApiFactory
import com.example.compose.data.repository.RedditRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RedditViewModel : ViewModel() {

    private val _posts = MutableStateFlow<List<RedditPost>>(emptyList())
    val posts: StateFlow<List<RedditPost>> = _posts

    val repository = RedditRepository()

    fun loadPosts(subreddit: String = "kotlin") {
        viewModelScope.launch {
            try {
                val posts = repository.loadPosts(subreddit)
                _posts.value = posts
            } catch (e: Exception) {
                Log.d("RedditViewModel", "Exception: ${e.message}", e)
                _posts.value = emptyList()
            }
        }
    }
}