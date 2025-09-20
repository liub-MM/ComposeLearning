package com.example.compose.presentation.reddit

import android.app.Application
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.compose.domain.useCases.ClearTokenUseCase
import com.example.compose.domain.useCases.GetTokenUseCase
import com.example.compose.domain.useCases.LoadCommentsUseCase
import com.example.compose.domain.useCases.LoadPostUseCase
import com.example.compose.domain.useCases.SaveTokenUseCase
import com.example.compose.domain.useCases.VoteUseCase

class RedditViewModelFactory(
   val application: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RedditViewModel::class.java)) {
            return RedditViewModel(application = application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: $modelClass")
    }
}
