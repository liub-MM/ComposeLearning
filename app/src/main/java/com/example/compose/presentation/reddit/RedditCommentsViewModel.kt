package com.example.compose.presentation.reddit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.compose.domain.entity.RedditComment
import com.example.compose.domain.useCases.LoadCommentsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RedditCommentsViewModel(
    private val loadCommentsUseCase: LoadCommentsUseCase,
) : ViewModel() {

    private val _comments = MutableStateFlow<List<RedditComment>>(emptyList())
    val comments : StateFlow <List<RedditComment>> = _comments


    fun loadComments(subreddit : String, postId: String) {
        viewModelScope.launch {
            _comments.value = loadCommentsUseCase(postId = postId, subreddit = subreddit)
        }
    }
}