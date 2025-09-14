package com.example.compose.ui.theme.VkLessons

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.compose.presentation.comments.CommentsViewModel
import com.example.compose.presentation.comments.CommentsViewModelFactory
import com.example.compose.ui.theme.VkLessons.VkLessons.FeedPost
import com.example.compose.ui.theme.VkLessons.VkLessons.PostComment

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommentsScreen(
    feedPost: FeedPost,
    onBack: () -> Unit,
) {
    val viewModel: CommentsViewModel = viewModel(factory = CommentsViewModelFactory(feedPost))

  /*  LaunchedEffect(feedPost.id) {
        viewModel.loadComments(feedPost)
    }*/

    val screenState = viewModel.screenState.observeAsState(CommentsScreenState.Initial)
    val currentState = screenState.value

    if (currentState is CommentsScreenState.Comments) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Comments for feed Post id: ${currentState.feedPost.id}") },
                    navigationIcon = {
                        IconButton(onClick = { onBack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                        }
                    }
                )
            }
        ) { paddingValues ->
            LazyColumn(modifier = Modifier.padding(paddingValues)) {
                items(currentState.comments, key = { it.id }) { comment ->
                    PostComment(comment = comment)
                }
                item {
                    Spacer(modifier = Modifier.height(70.dp))

                }

            }
        }
    }
}

@Preview
@Composable
private fun PreviewX() {
    PostComment(comment = PostComment(id = 0))

}

@Composable
fun PostComment(comment: PostComment) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Image(
            modifier = Modifier
                .padding(top = 20.dp)
                .size(80.dp),
            painter = painterResource(comment.authorAvatarId),
            contentDescription = null
        )
        Spacer(modifier = Modifier.width(15.dp))

        Column {
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "${comment.authorName} CommentId: ${comment.id}",
                fontSize = 15.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = comment.commentText,
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = comment.publicationDate,
                fontSize = 15.sp
            )
            Spacer(modifier = Modifier.height(20.dp))

        }

    }

}


