package com.example.compose.ui.theme.VkLessons

import androidx.lifecycle.ViewModel
import com.example.compose.R
import com.example.compose.ui.theme.VkLessons.VkLessons.FeedPost
import com.example.compose.ui.theme.VkLessons.VkLessons.StatisticItem
import com.example.compose.ui.theme.VkLessons.VkLessons.StatisticType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class NewsFeedViewModel : ViewModel() {

        private val _screenState = MutableStateFlow<HomeScreenState>(HomeScreenState.Initial)
        val screenState: StateFlow<HomeScreenState> = _screenState

        init {
            _screenState.value = HomeScreenState.Posts(generatePosts())
        }

        fun onStatisticClick(postId: Int, type: StatisticType) {
            val currentState = _screenState.value
            if (currentState is HomeScreenState.Posts) {
                val updatedPosts = currentState.posts.map { post ->
                    if (post.id == postId) {
                        val updatedStats = post.statistic.map {
                            if (it.statisticType == type) it.copy(count = it.count + 1) else it
                        }
                        post.copy(statistic = updatedStats)
                    } else post
                }
                _screenState.value = HomeScreenState.Posts(updatedPosts)
            }
        }

        private fun generatePosts(): List<FeedPost> = List(10) { index ->
            FeedPost(
                id = index,
                communityName = "Community $index",
                publicationDate = "2025-07-30",
                avatarResId = R.drawable.post_comunity_thumbnail,
                contentText = "This is post #$index",
                contentImageResId = R.drawable.post_content_image,
                statistic = listOf(
                    StatisticItem(StatisticType.VIEWS, 100 + index),
                    StatisticItem(StatisticType.LIKES, 50 + index),
                    StatisticItem(StatisticType.COMMENTS, 10 + index),
                    StatisticItem(StatisticType.SHARES, 5 + index)
                )
            )
        }
    }


