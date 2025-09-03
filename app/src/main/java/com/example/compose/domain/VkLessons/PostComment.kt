package com.example.compose.domain.VkLessons

import com.example.compose.R


data class PostComment(
    val id: Int,
    val authorName: String = "Author",
    val authorAvatarId: Int = R.drawable.ic_launcher_foreground,
    val commentText: String = "Long comment text",
    val publicationDate: String = "14:00"
)
