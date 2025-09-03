package com.example.compose.navigationVk

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

class NavigationState(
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
    navController: NavHostController = rememberNavController()
) : NavigationState {
    return remember {
        NavigationState(navController)
    }

}