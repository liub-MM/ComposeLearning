package com.example.compose.data.repository

import com.example.compose.data.RedditPost
import com.example.compose.data.network.ApiFactory
import com.example.compose.presentation.reddit.RedditComment

interface RedditRepository {

    suspend fun loadPosts(subreddit: String): List<RedditPost>
    suspend fun loadComments (postId : String) : List<RedditComment>
}