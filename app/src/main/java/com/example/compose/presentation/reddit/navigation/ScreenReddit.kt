package com.example.compose.presentation.reddit.navigation

sealed class ScreenReddit(val route : String) {

    object Posts : ScreenReddit(ROUTE_POSTS)
    object Comments : ScreenReddit(ROUTE_COMMENTS)

companion object {
    const val ROUTE_POSTS = "posts"
    const val ROUTE_COMMENTS = "comments"
}

}