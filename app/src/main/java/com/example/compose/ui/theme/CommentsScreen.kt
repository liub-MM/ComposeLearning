package com.example.compose.ui.theme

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
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose.domain.FeedPost
import com.example.compose.domain.PostComment

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommentsScreen(
    feedPost: FeedPost,
    comments: List<PostComment>,
    onBack : () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {Text( "Comments for feed Post id: ${feedPost.id}") },

                navigationIcon = {
                    IconButton(onClick = {onBack()}) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null
                        )
                    }
                })
        }) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
        ) {
            items(
                items = comments,
                key = { it.id }
            )
            { comment ->
                PostComent(comment = comment)
            }
        }
    }
}
private val feedPost = FeedPost()
private val comments = listOf<PostComment>()

@Preview
@Composable
private fun PreviewX () {
    PostComent(comment = PostComment(id = 0))

}

@Composable
private fun PostComent(comment: PostComment) {
    Row(modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp)
    ) {
        Image(
            modifier = Modifier.padding(top = 20.dp).size(80.dp),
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


