package com.example.compose.domain.useCases

import com.example.compose.domain.entity.RedditPost
import com.example.compose.domain.repository.RedditRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoadPostUseCase @Inject constructor(private val repositoryImpl: RedditRepository) {
    operator fun invoke(subreddit : String, token : String?) : Flow<List<RedditPost>> {
        return repositoryImpl.loadPosts(subreddit, token)
    }
}