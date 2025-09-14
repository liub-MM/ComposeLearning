package com.example.compose.data.repository

import android.util.Log
import com.example.compose.data.RedditComment
import com.example.compose.data.RedditPost
import com.example.compose.data.network.ApiFactory
import com.example.compose.domain.repository.RedditRepository

class RedditRepositoryImpl : RedditRepository {
    override suspend fun loadPosts(subreddit: String, token: String?): List<RedditPost> {
        val response = if (token != null) {
            ApiFactory.api.getPostsAuth("bearer $token", subreddit, limit = 20)
        } else {
            ApiFactory.api.getPosts(subreddit, limit = 5)
        }

        if (response.isSuccessful) {
            Log.d("Apiafter", response.body()?.data?.after ?: "")
            val body = response.body()
            Log.d("API", "NO Error: ${response.code()} ${response.errorBody()?.string()}")
            return body?.data?.children?.map { it.data } ?: emptyList()

        }
        Log.d("API", "Error: ${response.code()} ${response.errorBody()?.string()}")
        return emptyList()
    }

    override suspend fun loadComments(subreddit: String, postId: String): List<RedditComment> {
        val response = ApiFactory.api.getComments(subreddit, postId)
        val comments = response[1].data.children


        return comments.mapNotNull { child ->
            child.data as? RedditComment
        }
    }

    override suspend fun vote(token: String, post: RedditPost, dir: Int): Boolean {
        val fullname = "t3_${post.id}"
        val response = ApiFactory.api.vote("bearer $token", fullname, dir)
        return response.isSuccessful
    }
}