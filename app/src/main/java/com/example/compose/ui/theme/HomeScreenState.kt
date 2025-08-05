package com.example.compose.ui.theme

import com.example.compose.domain.FeedPost
import com.example.compose.domain.PostComment

sealed class HomeScreenState {
    object Initial : HomeScreenState()
    data class Posts(val posts: List<FeedPost>) : HomeScreenState()
    data class Comments(val feedPost: FeedPost, val comments: List<PostComment>) : HomeScreenState()
}
