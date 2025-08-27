package com.example.compose

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.compose.data.ApiFactory
import com.example.compose.data.ApiService
import com.example.compose.data.RedditPost
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class RedditViewModel : ViewModel() {

    private val _posts = MutableStateFlow<List<RedditPost>>(emptyList())
    val posts: StateFlow<List<RedditPost>> = _posts

    fun loadPosts(subreddit: String = "androiddev") {
        viewModelScope.launch {
            try {
                val response = ApiFactory.api.getPosts(subreddit, limit = 10)
                if (response.isSuccessful) {
                    val body = response.body()
                    _posts.value = body?.data?.children?.map { it.data } ?: emptyList()
                }
            } catch (e: Exception) {
                Log.d("RedditViewModel", "Exception: ${e.message}", e)
                _posts.value = emptyList()
            }
        }
    }
}
