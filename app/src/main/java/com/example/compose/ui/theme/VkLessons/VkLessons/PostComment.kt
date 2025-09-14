package com.example.compose.ui.theme.VkLessons.VkLessons

import com.example.compose.R


data class PostComment(
    val id: Int,
    val authorName: String = "Author",
    val authorAvatarId: Int = R.drawable.ic_launcher_foreground,
    val commentText: String = "Long comment text",
    val publicationDate: String = "14:00"
)
