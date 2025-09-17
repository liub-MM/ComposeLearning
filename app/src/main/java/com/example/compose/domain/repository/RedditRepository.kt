package com.example.compose.domain.repository

import com.example.compose.domain.entity.RedditComment
import com.example.compose.domain.entity.RedditPost
import kotlinx.coroutines.flow.Flow

interface RedditRepository {

     fun loadPosts(subreddit: String, token: String?): Flow<List<RedditPost>>
    suspend fun loadComments (subreddit: String,postId : String) : List<RedditComment>

    suspend fun vote(token: String, post: RedditPost, dir: Int) : Boolean
}