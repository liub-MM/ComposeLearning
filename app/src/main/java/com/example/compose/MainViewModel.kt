package com.example.compose

import androidx.lifecycle.ViewModel
import com.example.compose.domain.FeedPost
import com.example.compose.domain.StatisticItem
import com.example.compose.domain.StatisticType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class MainViewModel : ViewModel() {
    private val _feedPosts = MutableStateFlow<List<FeedPost>>(generatePosts())
    val feedPosts: StateFlow<List<FeedPost>> = _feedPosts


    fun generatePosts(): List<FeedPost> {
        return List(10) { index ->
            FeedPost(
                id = index,
                communityName = "Community $index",
                publicationDate = "2025-07-30",
                avatarResId = R.drawable.post_comunity_thumbnail,
                contentText = "This is post #$index",
                contentImageResId = R.drawable.post_content_image,
                statistic = listOf(
                    StatisticItem(StatisticType.VIEWS, count = 100 + index),
                    StatisticItem(StatisticType.LIKES, count = 50 + index),
                    StatisticItem(StatisticType.COMMENTS, count = 10 + index),
                    StatisticItem(StatisticType.SHARES, count = 5 + index)
                )
            )
        }
    }


    fun deletePost(postId: Int) {
        _feedPosts.update { posts ->
            posts.filterNot { it.id == postId }
        }
    }


    fun onStatisticClick(postId: Int, type: StatisticType) {
        _feedPosts.update { posts ->
            posts.map { post ->
                if (post.id == postId) {
                    val updatedStats = post.statistic.map {
                        if (it.statisticType == type) it.copy(count = it.count + 1) else it
                    }
                    post.copy(statistic = updatedStats)
                } else post
            }
        }
    }

}