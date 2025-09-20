package com.example.compose.presentation.reddit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class RedditCommentsViewModelFactory(
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RedditCommentsViewModel::class.java)) {
            return RedditCommentsViewModel() as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: $modelClass")
    }
}
