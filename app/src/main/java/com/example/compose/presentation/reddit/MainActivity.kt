package com.example.compose.presentation.reddit

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModelProvider
import com.example.compose.data.repository.RedditRepositoryImpl
import com.example.compose.data.repository.TokenRepositoryImpl
import com.example.compose.domain.useCases.ClearTokenUseCase
import com.example.compose.domain.useCases.GetTokenUseCase
import com.example.compose.domain.useCases.LoadCommentsUseCase
import com.example.compose.domain.useCases.LoadPostUseCase
import com.example.compose.domain.useCases.SaveTokenUseCase
import com.example.compose.domain.useCases.VoteUseCase
import com.example.compose.presentation.reddit.navigation.RedditNavGraph
import com.example.compose.presentation.reddit.navigation.ScreenReddit
import com.example.compose.presentation.reddit.navigation.rememberNavigationState
import com.example.compose.ui.theme.ComposeTheme

class MainActivity : ComponentActivity() {


    private val redirectUri = "myapp://auth"
    private lateinit var redditViewModel: RedditViewModel
    private lateinit var redditCommentsViewModel: RedditCommentsViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        val tokenRepository = TokenRepositoryImpl(this)
        val redditRepository = RedditRepositoryImpl()


        val clearTokenUseCase = ClearTokenUseCase(tokenRepository)
        val getTokenUseCase = GetTokenUseCase(tokenRepository)
        val saveTokenUseCase = SaveTokenUseCase(tokenRepository)
        val loadPostUseCase = LoadPostUseCase(redditRepository)
        val voteUseCase = VoteUseCase(redditRepository)

        val factory = RedditViewModelFactory(
            clearTokenUseCase,
            getTokenUseCase,
            saveTokenUseCase,
            loadPostUseCase,
            voteUseCase
        )

        val loadCommentsUseCase = LoadCommentsUseCase(redditRepository)
        val commentsFactory = RedditCommentsViewModelFactory(loadCommentsUseCase)

        redditViewModel = ViewModelProvider(this, factory)[RedditViewModel::class.java]
        if (getTokenUseCase() != null) {
            redditViewModel.onTokenReceived(getTokenUseCase()!!)
        }

        redditCommentsViewModel =
            ViewModelProvider(this, commentsFactory)[RedditCommentsViewModel::class.java]


        setContent {
            ComposeTheme {
                val navState = rememberNavigationState()
                val hasToken by redditViewModel.hasToken.collectAsState()
                val posts by redditViewModel.posts.collectAsState()
                var subr = redditViewModel.sub.collectAsState()
                Box(
                    modifier = Modifier.Companion
                        .fillMaxSize()
                        .background(color = Color.Companion.White)
                ) {

                    if (!hasToken) {
                        LoginScreen {
                            startLogin()
                        }

                    } else {
                        LaunchedEffect(Unit) {
                            redditViewModel.loadPosts(subr.value)
                        }
                        RedditNavGraph(
                            navHostController = navState.navHostController,
                            commentsScreenContent = { postId ->
                                RedditCommentsScreen(
                                    postId = postId,
                                    viewModel = redditCommentsViewModel,
                                    loadComments = {
                                        redditCommentsViewModel.loadComments(
                                            subreddit = subr.value,
                                            postId = postId
                                        )
                                    }
                                ) { }
                            },
                            postsScreenContent = {
                                RedditScreen(
                                    posts = posts,
                                    onLikeClick = { post ->
                                        if (post.likes == true) {
                                            redditViewModel.votePost(post, 0)
                                        } else {
                                            redditViewModel.votePost(post, 1)

                                        }
                                    },
                                    onLogoutClick = { redditViewModel.logout() },
                                    onSearch = { subreddit ->
                                        if (subreddit.isNotEmpty()) {
                                            redditViewModel.setSubreddit(subreddit)
                                            redditViewModel.loadPosts(subreddit)
                                        }
                                    },
                                    onCommentsClick = { post ->
                                        navState.navigateTo("${ScreenReddit.ROUTE_COMMENTS}/${post.id}")
                                    })
                            }
                        )


                    }
                }
            }

        }
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        handleAuthIntent(intent)
    }


    private fun handleAuthIntent(intent: Intent?) {
        val uri = intent?.data ?: return

        if (uri.toString().startsWith(redirectUri)) {
            val fragment = uri.fragment ?: return
            val params = fragment.split("&").mapNotNull {
                val parts = it.split("=")
                if (parts.size == 2) parts[0] to parts[1] else null
            }.toMap()

            when {
                params.containsKey("access_token") -> {
                    val token = params["access_token"]!!
                    redditViewModel.onTokenReceived(token)
                    Log.d("AUTH", "Access token = $token")
                }

                params["error"] == "access_denied" -> {
                    redditViewModel.logout()
                    Log.d("AUTH", "User denied access")
                }
            }
        }
    }


    private fun startLogin() {
        val clientId = "tchvgJCgHKC_9cYFuHhtfA"
        val redirect = "myapp://auth"

        val authUri = Uri.Builder()
            .scheme("https")
            .authority("www.reddit.com")
            .appendPath("api")
            .appendPath("v1")
            .appendPath("authorize.compact")
            .appendQueryParameter("client_id", clientId)
            .appendQueryParameter("response_type", "token")
            .appendQueryParameter("state", "random123")
            .appendQueryParameter("redirect_uri", redirect)
            .appendQueryParameter("duration", "temporary")
            .appendQueryParameter("scope", "identity,read,vote,submit")
            .build()

        Log.d("AUTH", "Auth URL = $authUri")
        startActivity(Intent(Intent.ACTION_VIEW, authUri))
    }


}




