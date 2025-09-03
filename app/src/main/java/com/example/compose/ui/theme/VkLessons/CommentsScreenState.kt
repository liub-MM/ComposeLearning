package com.example.compose.ui.theme.VkLessons

import com.example.compose.domain.VkLessons.FeedPost
import com.example.compose.domain.VkLessons.PostComment

sealed class CommentsScreenState {
    object Initial : CommentsScreenState()
    data class Comments(
        val feedPost: FeedPost,
        val comments: List<PostComment>,
    ) : CommentsScreenState()
}
