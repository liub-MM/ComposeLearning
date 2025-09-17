package com.example.compose.data

data class RedditListingResponse(val data: RedditListingData)
data class RedditListingData(
    val children: List<RedditPostContainer>,
    val after: String?,
)

data class RedditPostContainer(val data: RedditPostDto)
data class RedditPostDto(
    val id: String,
    val title: String,
    val selftext: String?,
    val author: String,
    val num_comments: Int,
    val ups : Int,
    val downs : Int,
    val likes: Boolean?
)
