package com.example.compose.ui.theme

data class UiState(
    val homeState: HomeScreenState = HomeScreenState.Initial,
    val favouriteCount: Int = 0,
    val profileCount: Int = 0
)
