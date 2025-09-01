package com.example.compose.domain.useCases

import com.example.compose.data.RedditPost
import com.example.compose.data.repository.RedditRepository
import com.example.compose.data.repository.RedditRepositoryImpl

class LoadPostUseCase(private val repositoryImpl: RedditRepositoryImpl) {
   suspend operator fun invoke(subreddit : String) : List<RedditPost> {
        return repositoryImpl.loadPosts(subreddit)
    }
}