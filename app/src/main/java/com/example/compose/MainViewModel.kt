package com.example.compose

import androidx.lifecycle.ViewModel
import com.example.compose.domain.FeedPost
import com.example.compose.domain.PostComment
import com.example.compose.domain.StatisticItem
import com.example.compose.domain.StatisticType
import com.example.compose.ui.theme.HomeScreenState
import com.example.compose.ui.theme.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class MainViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        UiState(homeState = HomeScreenState.Posts(generatePosts()))
    )
    val uiState: StateFlow<UiState> = _uiState

    fun incrementFavouriteCount() {
        _uiState.update { it.copy(favouriteCount = it.favouriteCount + 1) }
    }

    fun incrementProfileCount() {
        _uiState.update { it.copy(profileCount = it.profileCount + 1) }
    }

    fun deletePost(postId: Int) {
        val currentState = _uiState.value.homeState
        if (currentState is HomeScreenState.Posts) {
            val updatedPosts = currentState.posts.filterNot { it.id == postId }
            _uiState.update { it.copy(homeState = HomeScreenState.Posts(updatedPosts)) }
        }
    }

    fun onStatisticClick(postId: Int, type: StatisticType) {
        val currentState = _uiState.value.homeState
        if (currentState is HomeScreenState.Posts) {
            val updatedPosts = currentState.posts.map { post ->
                if (post.id == postId) {
                    val updatedStats = post.statistic.map {
                        if (it.statisticType == type) it.copy(count = it.count + 1) else it
                    }
                    post.copy(statistic = updatedStats)
                } else post
            }
            _uiState.update { it.copy(homeState = HomeScreenState.Posts(updatedPosts)) }
        }
    }



    fun openComments(post: FeedPost) {
        _uiState.update {
            it.copy(homeState = HomeScreenState.Comments(post, generateCommentsForPost(post)))
        }
    }

    fun onBackFromComments() {
        val currentPosts = (_uiState.value.homeState as? HomeScreenState.Comments)?.feedPost
        _uiState.update {
            it.copy(homeState = HomeScreenState.Posts(generatePosts()))
        }
    }

    // Тимчасово створимо коментарі
    private fun generateCommentsForPost(post: FeedPost): List<PostComment> {
        return List(5) { i ->
            PostComment(
                id = i,
                authorName = "User $i",
                commentText = "This is comment #$i",
                publicationDate = "2025-08-04",
                authorAvatarId = post.avatarResId
            )
        }
    }





    private fun generatePosts(): List<FeedPost> {
        return List(10) { index ->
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
}
