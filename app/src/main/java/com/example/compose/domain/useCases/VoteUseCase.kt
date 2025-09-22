package com.example.compose.domain.useCases

import com.example.compose.domain.entity.RedditPost
import com.example.compose.domain.repository.RedditRepository
import javax.inject.Inject

class VoteUseCase @Inject constructor(private val redditRepository: RedditRepository) {
    suspend operator fun invoke (token:String, post: RedditPost, dir : Int): Boolean {
        return redditRepository.vote(token,post,dir)
    }
}