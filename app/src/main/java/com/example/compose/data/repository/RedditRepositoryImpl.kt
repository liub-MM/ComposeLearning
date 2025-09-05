package com.example.compose.data.repository

import com.example.compose.data.RedditComment
import com.example.compose.data.RedditPost
import com.example.compose.data.network.ApiFactory

class RedditRepositoryImpl : RedditRepository {
    override suspend fun loadPosts(subreddit: String): List<RedditPost> {
        val response = ApiFactory.api.getPosts(subreddit, limit = 10)
        if (response.isSuccessful) {
            val body = response.body()
            return body?.data?.children?.map { it.data } ?: emptyList()
        }
        return emptyList()
    }

    override suspend fun loadComments(subreddit: String, postId: String): List<RedditComment> {
        val response = ApiFactory.api.getComments(subreddit, postId)
        val comments = response[1].data.children


        return comments.mapNotNull { child ->
            child.data as? RedditComment
        }
    }

    override suspend fun vote(token: String,post: RedditPost, dir: Int) : Boolean {
        val fullname = "t3_${post.id}"
        val response = ApiFactory.api.vote("bearer $token", fullname, dir)
        return response.isSuccessful
    }
}