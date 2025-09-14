package com.example.compose.domain.repository

import com.example.compose.data.RedditComment
import com.example.compose.data.RedditPost

interface RedditRepository {

    suspend fun loadPosts(subreddit: String, token: String?): List<RedditPost>
    suspend fun loadComments (subreddit: String,postId : String) : List<RedditComment>

    suspend fun vote(token: String, post: RedditPost, dir: Int) : Boolean
}