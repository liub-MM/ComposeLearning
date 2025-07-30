package com.example.compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.compose.InstaLessons.InstaViewModel
import com.example.compose.InstaLessons.LogoWithPosts
import com.example.compose.ui.theme.ComposeTheme
import com.example.compose.ui.theme.MyScreen

class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<MainViewModel>()
    private val instaViewModel by viewModels<InstaViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeTheme {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(color = Color.White)
                ) {
                   MyScreen(viewModel)
                }
            }

        }
    }

    @Composable
    private fun Test2() {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White)
        ) {
            val models = instaViewModel.models.observeAsState(listOf())
            LazyVerticalGrid(columns = GridCells.Fixed(1)) {
                items(models.value) { model ->
                    LogoWithPosts (
                        model = model,
                        onFollowClickListener = {
                            instaViewModel.changeFollowStatus(it)
                        }
                    )
                }
            }

        }
    }


    @Composable
    private fun Test() {
        LazyColumn {
            items(100) {
                MyScreen(viewModel =viewModel)
            }
        }


    }
}