package com.example.compose.presentation.reddit

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.compose.domain.entity.RedditPost
import com.example.compose.domain.useCases.ClearTokenUseCase
import com.example.compose.domain.useCases.GetTokenUseCase
import com.example.compose.domain.useCases.LoadPostUseCase
import com.example.compose.domain.useCases.SaveTokenUseCase
import com.example.compose.domain.useCases.VoteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RedditViewModel @Inject constructor(
    private val clearTokenUseCase: ClearTokenUseCase,
    private val getTokenUseCase: GetTokenUseCase,
    private val saveTokenUseCase: SaveTokenUseCase,
    private val loadPostUseCase: LoadPostUseCase,
    private val voteUseCase: VoteUseCase,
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

    private var _sub = MutableStateFlow("boxing")
    var sub: StateFlow<String> = _sub


    fun setSubreddit(newSub: String) {
        _sub.value = newSub
    }

    fun votePost(post: RedditPost, dir: Int) {
        viewModelScope.launch {

            val token = getTokenUseCase.invoke() ?: return@launch
            Log.d("VIEW", token)
            val success = voteUseCase(token, post, dir)
            if (success) {
                Log.d("success", "success $post")

                val updated = post.copy(
                    ups = when (dir) {
                        1 -> post.ups + 1
                        -1 -> post.ups - 1
                        else -> post.ups
                    },
                    likes = when (dir) {
                        1 -> false
                        -1 -> true
                        else -> null
                    }
                )
                _posts.value = _posts.value.map {
                    (if (it.id == post.id) updated else it)
                }
                // delay(1000)
                val subreddit = _sub.value
                loadPosts(subreddit)
            } else {
                Log.d("success", "false $dir $post")

            }


        }
    }

    fun loadPosts(subreddit: String) {
        viewModelScope.launch {
            try {
                val token = getTokenUseCase.invoke()
                loadPostUseCase.invoke(subreddit, token).filter { it.isNotEmpty() }.collect {
                    _posts.value = it
                }
            } catch (e: Exception) {
                Log.d("RedditViewModel", "Exception: ${e.message}", e)
                _posts.value = emptyList()
            }
        }
    }
}