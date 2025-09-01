package com.example.compose.data.repository

import com.example.compose.data.RedditPost
import com.example.compose.data.network.ApiFactory
import com.example.compose.presentation.reddit.RedditComment

class RedditRepositoryImpl : RedditRepository {
    override suspend fun loadPosts(subreddit: String): List<RedditPost> {
        val response = ApiFactory.
        api.getPosts(subreddit, limit = 10)
        if (response.isSuccessful) {
            val body = response.body()
            return body?.data?.children?.map { it.data } ?: emptyList()
        }
        return emptyList()
    }

    override suspend fun loadComments(postId: String): List<RedditComment> {
        val url = "https://oauth.reddit.com/comments/$postId"
    return  emptyList()
    }
}