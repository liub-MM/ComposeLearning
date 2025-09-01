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
import com.example.compose.domain.useCases.LoadPostUseCase
import com.example.compose.domain.useCases.SaveTokenUseCase
import com.example.compose.ui.theme.ComposeTheme

class MainActivity : ComponentActivity() {


    private val redirectUri = "myapp://auth"
    private lateinit var redditViewModel: RedditViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val tokenRepository = TokenRepositoryImpl(this)
        val redditRepository = RedditRepositoryImpl()

        // 2. Створюємо useCases на основі репозиторіїв
        val clearTokenUseCase = ClearTokenUseCase(tokenRepository)
        val getTokenUseCase = GetTokenUseCase(tokenRepository)
        val saveTokenUseCase = SaveTokenUseCase(tokenRepository)
        val loadPostUseCase = LoadPostUseCase(redditRepository)

        val factory = RedditViewModelFactory(
            clearTokenUseCase,
            getTokenUseCase,
            saveTokenUseCase,
            loadPostUseCase
        )

        redditViewModel = ViewModelProvider(this, factory)[RedditViewModel::class.java]


        setContent {


            ComposeTheme {

                val hasToken by redditViewModel.hasToken.collectAsState()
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
                        val posts by redditViewModel.posts.collectAsState()
                        LaunchedEffect(hasToken) {
                            if (hasToken) {
                                redditViewModel.loadPosts()
                            }
                        }
                        RedditScreen(posts, onLogoutClick = {
                            redditViewModel.logout()
                        }) {


                        }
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
                    redditViewModel.logout() // або просто залишаємо на loginScreen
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
