package com.example.compose.presentation.comments

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.compose.ui.theme.VkLessons.VkLessons.FeedPost
import com.example.compose.ui.theme.VkLessons.VkLessons.PostComment
import com.example.compose.ui.theme.VkLessons.CommentsScreenState

class CommentsViewModel(
    feedPost: FeedPost
) : ViewModel() {


    private val _screenState = MutableLiveData<CommentsScreenState>(CommentsScreenState.Initial)
    val screenState: LiveData<CommentsScreenState> = _screenState

    fun loadComments(feedPost: FeedPost) {
        val comments = generateCommentsForPost(feedPost)
        _screenState.value = CommentsScreenState.Comments(feedPost, comments)
    }

    fun onBack() {
        _screenState.value = CommentsScreenState.Initial
    }

    init {
        loadComments(feedPost)
    }
     fun generateCommentsForPost(post: FeedPost): List<PostComment> {
        return List(15) { i ->
            PostComment(
                id = i,
                authorName = "User $i",
                commentText = "This is comment #$i",
                publicationDate = "2025-08-04",
                authorAvatarId = post.avatarResId
            )
        }
    }
}