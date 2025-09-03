package com.example.compose.presentation.reddit.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun RedditNavGraph(
    navHostController: NavHostController,
    commentsScreenContent: @Composable (String) -> Unit,
    postsScreenContent: @Composable () -> Unit,
) {

    NavHost(
        navHostController,
        startDestination = ScreenReddit.ROUTE_POSTS
    ) {
        composable("${ScreenReddit.ROUTE_COMMENTS}/{postId}") { backStackEntry ->
            val postId = backStackEntry.arguments?.getString("postId") ?: ""
            commentsScreenContent(postId)
        }
        composable(ScreenReddit.ROUTE_POSTS) {
            postsScreenContent()
        }

    }
}