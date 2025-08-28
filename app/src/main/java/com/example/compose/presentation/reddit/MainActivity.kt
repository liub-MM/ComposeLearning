package com.example.compose.presentation.reddit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.compose.ui.theme.ComposeTheme

class MainActivity : ComponentActivity() {

    private val redditViewModel by viewModels<RedditViewModel>()

    private val clientId = "tchvgJCgHKC_9cYFuHhtfA"
    private val redirectUri = "myapp://auth"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeTheme {
                Box(
                    modifier = Modifier.Companion
                        .fillMaxSize()
                        .background(color = Color.Companion.White)
                ) {
                    val posts by redditViewModel.posts.collectAsState()
                    LaunchedEffect(Unit) {
                        redditViewModel.loadPosts()
                    }
                    RedditScreen(posts)
                }
            }

        }
    }
}
