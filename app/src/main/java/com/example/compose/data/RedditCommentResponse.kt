package com.example.compose.data


data class RedditCommentResponse(
    val data: RedditCommentListing
)

data class RedditCommentListing(
    val children: List<RedditCommentContainer>
)

data class RedditCommentContainer(
    val data: RedditCommentDto
)

data class RedditCommentDto(
    val id: String,
    val author: String,
    val body: String,
    val score: Int
)
