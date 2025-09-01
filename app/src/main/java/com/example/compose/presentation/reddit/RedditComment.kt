package com.example.compose.presentation.reddit

data class RedditComment(
    val id : String,
    val author : String,
    val body : String,
    val score : Int
)
