package com.example.compose.presentation.reddit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.compose.domain.useCases.ClearTokenUseCase
import com.example.compose.domain.useCases.GetTokenUseCase
import com.example.compose.domain.useCases.LoadCommentsUseCase
import com.example.compose.domain.useCases.LoadPostUseCase
import com.example.compose.domain.useCases.SaveTokenUseCase

class RedditViewModelFactory(
    private val clearTokenUseCase: ClearTokenUseCase,
    private val getTokenUseCase: GetTokenUseCase,
    private val saveTokenUseCase: SaveTokenUseCase,
    private val loadPostUseCase: LoadPostUseCase,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RedditViewModel::class.java)) {
            return RedditViewModel(
                clearTokenUseCase,
                getTokenUseCase,
                saveTokenUseCase,
                loadPostUseCase,

            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: $modelClass")
    }
}
