package com.example.compose.ui.theme.VkLessons.VkLessons

import com.example.compose.R

data class FeedPost(
    val id :Int = 0,
    val communityName : String = "kicked",
    val publicationDate : String = "14:00",
    val avatarResId : Int = R.drawable.post_comunity_thumbnail,
    val contentText : String = "Lorem bla bla bla",
    val contentImageResId : Int = R.drawable.post_content_image,
    val statistic : List<StatisticItem> = listOf(
        StatisticItem(StatisticType.VIEWS, 916),
        StatisticItem(StatisticType.SHARES, 7),
        StatisticItem(StatisticType.COMMENTS, 8),
        StatisticItem(StatisticType.LIKES, 16)
    )
)
