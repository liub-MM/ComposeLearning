package com.example.compose.data



data class RedditListingResponse(val data: RedditListingData)
data class RedditListingData(val children: List<RedditPostContainer>)
data class RedditPostContainer(val data: RedditPost)
data class RedditPost(
    val id: String,
    val title: String,
    val selftext: String,
    val author: String,
    val num_comments: Int
)
