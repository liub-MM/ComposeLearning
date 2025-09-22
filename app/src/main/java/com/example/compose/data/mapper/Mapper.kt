package com.example.compose.data.mapper

import com.example.compose.data.RedditCommentDto
import com.example.compose.data.RedditPostDto
import com.example.compose.domain.entity.RedditComment
import com.example.compose.domain.entity.RedditPost
import javax.inject.Inject

class Mapper @Inject constructor() {

    fun mapRedditPostDtoToRedditPost(posts: List<RedditPostDto>): List<RedditPost> {
        val redditPosts = mutableListOf<RedditPost>()
        for (post in posts) {
               val p = RedditPost(
                    id = post.id,
                    selftext = post.selftext,
                    ups = post.ups,
                    downs = post.downs,
                    num_comments = post.num_comments,
                    author = post.author,
                    likes = post.likes,
                    title = post.title
                )
            redditPosts.add(p)
        }
        return redditPosts
    }

    fun mapCommentsDtoToRedditComments(comments : List<RedditCommentDto>) : List<RedditComment> {
        val comms = mutableListOf<RedditComment>()
        for (comment in comments) {
            val com = RedditComment(
                id = comment.id,
                author = comment.author,
                body = comment.body,
                score = comment.score
            )
            comms.add(com)
        }
        return comms
    }
}