package com.example.compose.data.repository

import com.example.compose.data.RedditComment
import com.example.compose.data.RedditPost
import com.example.compose.data.network.ApiFactory

interface RedditRepository {

    suspend fun loadPosts(subreddit: String): List<RedditPost>
    suspend fun loadComments (subreddit: String,postId : String) : List<RedditComment>

    suspend fun vote(token: String,post: RedditPost, dir: Int) : Boolean
}