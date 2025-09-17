package com.example.compose.domain.useCases

import com.example.compose.domain.entity.RedditComment
import com.example.compose.domain.repository.RedditRepository

class LoadCommentsUseCase(private val repositoryImpl: RedditRepository) {
    suspend operator fun invoke (subreddit : String ,postId : String) : List<RedditComment> {
        return repositoryImpl.loadComments(subreddit,postId)
    }
}