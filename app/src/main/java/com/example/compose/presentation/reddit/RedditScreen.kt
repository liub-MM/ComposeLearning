package com.example.compose.presentation.reddit

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.compose.R
import com.example.compose.data.RedditPost


@Composable
fun RedditScreen(
    posts: List<RedditPost>,
    onLogoutClick: () -> Unit,
    onCommentsClick: () -> Unit,
) {
    LazyColumn(
        modifier = Modifier
            .padding(10.dp)
    ) {
        items(posts) { post ->
            RedditPostCard(post, onCommentsClick = {onCommentsClick()} )
        }
    }
    Button(onClick = { onLogoutClick() }) {
        Text("Logout", modifier = Modifier.padding(5.dp))
    }
}


@Composable
private fun RedditPostCard(
    post: RedditPost,
    onCommentsClick: () -> Unit
    ) {
    Column() {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(6.dp)
                .border(width = 2.dp, color = Color.Black)
        ) {
            Text(
                post.title,
                fontWeight = FontWeight.Companion.Bold,
                modifier = Modifier
                    .padding(8.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Made by ${post.author}",
                modifier = Modifier.padding(8.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))

            if (post.selftext.isNotBlank()) {
                Text(
                    post.selftext,
                    modifier = Modifier.padding(8.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Button(
                    onClick = onCommentsClick
                ) {
                    Image(
                        modifier = Modifier.size(30.dp),
                        painter = painterResource(R.drawable.ic_comment),
                        contentDescription = null
                    )
                    Text(" comments")

                }

            }
        }

    }
}



