package com.example.compose.data.repository

import com.example.compose.data.RedditPost
import com.example.compose.data.network.ApiFactory

class RedditRepository {

    suspend fun loadPosts(subreddit: String): List<RedditPost> {
        val response = ApiFactory.api.getPosts(subreddit, limit = 10)
        if (response.isSuccessful) {
            val body = response.body()
            return body?.data?.children?.map { it.data } ?: emptyList()
        }
        return emptyList()
    }
}