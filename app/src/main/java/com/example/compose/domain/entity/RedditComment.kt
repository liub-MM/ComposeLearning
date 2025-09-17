package com.example.compose.domain.entity

data class RedditComment(
    val id: String,
    val author: String,
    val body: String,
    val score: Int,
)
