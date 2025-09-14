package com.example.compose.ui.theme.VkLessons

import com.example.compose.ui.theme.VkLessons.VkLessons.FeedPost

sealed class HomeScreenState {
    object Initial : HomeScreenState()
    data class Posts(val posts: List<FeedPost>) : HomeScreenState()

}
