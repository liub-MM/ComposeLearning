package com.example.compose.presentation.main

/*import com.vk.api.sdk.VK
import com.vk.api.sdk.auth.VKAuthenticationResult
import com.vk.api.sdk.auth.VKScope*/
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.compose.instaLessons.InstagramViewModel
import com.example.compose.presentation.news.NewsFeedViewModel
import com.example.compose.ui.theme.ComposeTheme
import com.example.compose.presentation.news.MyScreen
import com.vk.id.AccessToken
import com.vk.id.VKID
import com.vk.id.VKIDAuthFail
import com.vk.id.auth.VKIDAuthCallback
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers


class MainActivity : ComponentActivity() {

    private val newsFeedViewModel by viewModels<NewsFeedViewModel>()
    private val instagramViewModel by viewModels<InstagramViewModel>()

    private val scope = CoroutineScope(Dispatchers.Main)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        VKID.init(this)
        // 2. Авторизація одразу при запуску


        // Відображення UI
        setContent {
            val viewModel: MainViewModel = viewModel()
            val authState = viewModel.authState.observeAsState(AuthState.Initial)

            ComposeTheme {
                when (authState.value) {
                    is AuthState.Auth -> {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.White)
                        ) {
                            MyScreen()
                        }
                    }

                    is AuthState.NotAuth,
                    is AuthState.Initial -> {
                        LoginScreen(
                            onLoginClick = {
                                VKID.instance.authorize(
                                    this,
                                    callback = object : VKIDAuthCallback {
                                        override fun onAuth(accessToken: AccessToken) {
                                            viewModel.onAuthSuccess(accessToken)
                                        }

                                        override fun onFail(fail: VKIDAuthFail) {
                                            viewModel.onAuthFail(fail)
                                        }
                                    }
                                )
                            }
                        )

                    }
                }

            }
        }
    }
}
