package com.example.compose.presentation.reddit

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.compose.R
import com.example.compose.domain.entity.RedditComment

@Composable
fun RedditCommentsScreen(
    postId: String,
    viewModel: RedditCommentsViewModel,
    loadComments: (String) -> Unit,
    onBackClick: () -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Column {
            val comments by viewModel.comments.collectAsState()
            Spacer(Modifier.height(10.dp))
            IconButton(
                onClick = { onBackClick() },
                modifier = Modifier.size(48.dp) // 48.dp - стандартний зручний розмір для натискання
            ) {
                Icon(
                    painter = painterResource(R.drawable.lefta),
                    contentDescription = "Повернутися назад",
                    tint = Color.Unspecified
                )
            }

            LaunchedEffect(postId) {
                loadComments(postId)
            }
            Spacer(Modifier.height(10.dp))

            LazyColumn(modifier = Modifier.padding(5.dp)) {

                items(comments) { comment ->
                    Comment(comment)
                }
            }
        }

    }
}


@Composable
private fun Comment(comment: RedditComment) {
    Card(
        modifier = Modifier.padding(10.dp),
        border = BorderStroke(
            width = 2.dp,
            color = Color.White
        )
    ) {
        Text(
            text = "${comment.author}: ${comment.body}",
            modifier = Modifier.padding(8.dp)
        )
        Spacer(modifier = Modifier.height(5.dp))
    }


}
