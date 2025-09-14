package com.example.compose.domain.useCases

import com.example.compose.data.RedditPost
import com.example.compose.domain.repository.RedditRepository
import com.example.compose.data.repository.RedditRepositoryImpl

class LoadPostUseCase(private val repositoryImpl: RedditRepository) {
   suspend operator fun invoke(subreddit : String, token : String?) : List<RedditPost> {
        return repositoryImpl.loadPosts(subreddit, token)
    }
}