package com.example.compose.ui.theme.VkLessons.VkLessons

data class StatisticItem(
    val statisticType: StatisticType,
    val count : Int = 0
)
enum class StatisticType {
    VIEWS, LIKES, COMMENTS, SHARES
}
