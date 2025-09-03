package com.example.compose.presentation.reddit.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

class RedditNavigationState(
    val navHostController: NavHostController,
    ) {

    fun navigateTo(route: String) {
        navHostController.navigate(route) {
            popUpTo(navHostController.graph.startDestinationId)
            launchSingleTop = true
        }
    }



}

@Composable
fun rememberNavigationState(
    navController: NavHostController = rememberNavController(),
): RedditNavigationState {
    return remember {
        RedditNavigationState(navController)
    }
}