package com.example.compose.domain.entity

data class RedditPost(

    val id: String,
    val title: String,
    val selftext: String?,
    val author: String,
    val num_comments: Int,
    val ups: Int,
    val downs: Int,
    val likes: Boolean?,
)