package com.example.compose.data.repository

import android.util.Log
import com.example.compose.data.mapper.Mapper
import com.example.compose.data.network.ApiFactory
import com.example.compose.domain.entity.RedditComment
import com.example.compose.domain.entity.RedditPost
import com.example.compose.domain.repository.RedditRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.merge
import javax.inject.Inject


class RedditRepositoryImpl @Inject constructor(val mapper : Mapper) : RedditRepository {
    override fun loadPosts(subreddit: String, token: String?): Flow<List<RedditPost>> = flow {
        val response = if (token != null) {

            ApiFactory.api.getPostsAuth("bearer $token", subreddit, limit = 20)
        } else {
            ApiFactory.api.getPosts(subreddit, limit = 5)
        }

        if (response.isSuccessful) {
            Log.d("ApiAfter", response.body()?.data?.after ?: "")
            val body = response.body()
            Log.d("API", "NO Error: ${response.code()} ${response.errorBody()?.string()}")

            val posts = body?.data?.children?.map { it.data  } ?: emptyList()
            emit(mapper.mapRedditPostDtoToRedditPost(posts)
            )
        } else {
            Log.d("API", "Error: ${response.code()} ${response.errorBody()?.string()}")
            emit(emptyList())
        }
    }

    fun <T> Flow<T>.mergeWith(another: Flow<T>): Flow<T> {
        return merge(this, another)
    }

    override suspend fun loadComments(subreddit: String, postId: String): List<RedditComment> {
        val response = ApiFactory.api.getComments(subreddit, postId)
        val comments = response[1].data.children
        val mappedComments = comments.mapNotNull { child ->
            child.data
        }
        return mapper.mapCommentsDtoToRedditComments(mappedComments)

    }

    override suspend fun vote(token: String, post: RedditPost, dir: Int): Boolean {
        val fullName = "t3_${post.id}"
        val response = ApiFactory.api.vote("bearer $token", fullName, dir)
        return response.isSuccessful
    }
}