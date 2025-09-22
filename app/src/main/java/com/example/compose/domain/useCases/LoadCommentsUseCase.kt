package com.example.compose.domain.useCases

import com.example.compose.domain.entity.RedditComment
import com.example.compose.domain.repository.RedditRepository
import javax.inject.Inject

class LoadCommentsUseCase @Inject constructor(private val repositoryImpl: RedditRepository) {
    suspend operator fun invoke (subreddit : String ,postId : String) : List<RedditComment> {
        return repositoryImpl.loadComments(subreddit,postId)
    }
}