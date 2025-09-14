package com.example.compose.domain.useCases

import com.example.compose.data.RedditComment
import com.example.compose.data.RedditPost
import com.example.compose.domain.repository.RedditRepository

class VoteUseCase(private val redditRepository: RedditRepository) {
    suspend operator fun invoke (token:String,post: RedditPost ,dir : Int): Boolean {
        return redditRepository.vote(token,post,dir)
    }
}