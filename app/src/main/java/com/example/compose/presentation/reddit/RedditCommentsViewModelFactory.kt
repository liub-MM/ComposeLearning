package com.example.compose.presentation.reddit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.compose.domain.useCases.LoadCommentsUseCase

class RedditCommentsViewModelFactory(
    private val loadCommentsUseCase: LoadCommentsUseCase,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RedditCommentsViewModel::class.java)) {
            return RedditCommentsViewModel(
                loadCommentsUseCase
                ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: $modelClass")
    }
}
