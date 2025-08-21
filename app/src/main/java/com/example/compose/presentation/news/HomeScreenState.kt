package com.example.compose.presentation.news

import com.example.compose.domain.FeedPost

sealed class HomeScreenState {
    object Initial : HomeScreenState()
    data class Posts(val posts: List<FeedPost>) : HomeScreenState()

}