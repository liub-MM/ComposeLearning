package com.example.compose.presentation.reddit

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose.R
import com.example.compose.data.RedditPost


@Composable
fun RedditScreen(
    posts: List<RedditPost>,
    onCommentsClick: (RedditPost) -> Unit,
    onLogoutClick: () -> Unit,
    onSearch : (String) -> Unit,
    onLikeClick: (RedditPost) -> Unit,
) {
    Column(modifier = Modifier.padding(10.dp)) {
        Row {
            Button(onClick = { onLogoutClick() }) {
                Text("Logout", modifier = Modifier.padding(5.dp))
            }
            var text by remember { mutableStateOf("") }
            Spacer(modifier = Modifier.width(6.dp))
            TextField(
                value = text,
                onValueChange = { newText -> text = newText },
                label = { Text("Search") },
                singleLine = true,
                keyboardOptions = KeyboardOptions.Default.copy(
                    imeAction = ImeAction.Search
                ),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        if (text.isNotBlank()){
                            onSearch(text)
                        }
                    }
                )
            )
        }
        LazyColumn(
            modifier = Modifier
                .padding(10.dp)
        ) {
            items(posts) { post ->
                RedditPostCard(
                    onCommentsClick = { onCommentsClick(post) },
                    onLikeClick = { onLikeClick(post) },
                    post = post
                )
            }
        }

    }

}


@Composable
private fun RedditPostCard(
    onCommentsClick: (RedditPost) -> Unit,
    post: RedditPost,
    onLikeClick: () -> Unit,
) {
    Column {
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

            post.selftext?.isNotBlank()?.let {
                if (!it) {
                    Text(
                        post.selftext,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Button(
                    onClick = { onCommentsClick(post) }
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            modifier = Modifier.size(30.dp),
                            painter = painterResource(R.drawable.ic_comment),
                            contentDescription = null
                        )
                        Text(" comments ${post.num_comments}")
                        Spacer(modifier = Modifier.width(5.dp))
                    }
                }
                Button(
                    modifier = Modifier,
                    onClick = { onLikeClick() }) {
                    if (post.likes == true) {
                        Text(
                            "likes ${post.ups}", Modifier
                                // .size(20.dp)
                                .background(Color.Cyan),
                            color = Color.Black
                        )
                    } else {
                        Text(
                            "likes ${post.ups}", Modifier
                                // .size(20.dp)
                                .background(Color.Yellow),
                            color = Color.Black
                        )


                    }
                }
                /*  Button(
                      modifier = Modifier.size(50.dp),
                      onClick = {}
                  ) {
                      if (post.likes == false) {
                          Text("likes ${post.downs}", Modifier
                              .size(20.dp)
                              .background(Color.Cyan))
                      } else {
                          Text("likes ${post.downs}", Modifier
                              .size(20.dp)
                              .background(Color.Yellow))

                      }

                  }*/

            }
        }

    }
}



