package com.example.compose.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose.R
import com.example.compose.domain.FeedPost
import com.example.compose.domain.StatisticType


@Preview
@Composable
private fun Xpreview() {
    MyScreen()
}

@Composable
fun MyScreen() {
    val selectedItemPosition = remember { mutableIntStateOf(0) }

    val items = listOf(
        NavigationItem.Home,
        NavigationItem.Favourite,
        NavigationItem.Profile
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedItemPosition.value == index,
                        onClick = { selectedItemPosition.value = index },
                        icon = { Icon(item.icon, contentDescription = null) },
                        label = { Text(stringResource(id = item.titleResId)) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Text(
            text = "",
            modifier = Modifier.padding(innerPadding)
        )
        VkNewsCard(feedPost = FeedPost())
    }
}


@Composable
fun VkNewsCard(feedPost: FeedPost) {

    val statistics = remember {
        feedPost.statistic.associateBy { it.statisticType }
            .mapValues { mutableIntStateOf(it.value.count) }
    }

    Card(modifier = Modifier.padding(8.dp)) {
        Spacer(modifier = Modifier.height(15.dp))

        PostCard(
            communityName = feedPost.communityName,
            publicationDate = feedPost.publicationDate,
            avatarResId = feedPost.avatarResId
        )

        Text(feedPost.contentText, fontSize = 20.sp, modifier = Modifier.padding(6.dp))

        Image(
            painter = painterResource(id = feedPost.contentImageResId),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .padding(6.dp),
            contentScale = ContentScale.FillWidth
        )

        Statistics(
            statistics = statistics,
            onStatClick = { type ->
                when (type) {
                    StatisticType.LIKES,
                    StatisticType.COMMENTS,
                    StatisticType.SHARES -> statistics[type]?.intValue = statistics[type]!!.intValue + 1
                    else -> {}
                }
            }
        )
    }
}


@Composable
fun PostCard(communityName: String, publicationDate: String, avatarResId: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape),
            painter = painterResource(id = avatarResId),
            contentDescription = null
        )
        Spacer(modifier = Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = communityName, fontSize = 15.sp)
            Text(text = publicationDate, fontSize = 10.sp)
        }
        Icon(Icons.Rounded.MoreVert, contentDescription = null)
    }
}


@Composable
fun Statistics(
    statistics: Map<StatisticType, MutableIntState>,
    onStatClick: (StatisticType) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp)
    ) {
        StatisticType.entries.forEach { type ->
            val icon = when (type) {
                StatisticType.VIEWS -> R.drawable.ic_views_count
                StatisticType.LIKES -> R.drawable.ic_like
                StatisticType.COMMENTS -> R.drawable.ic_comment
                StatisticType.SHARES -> R.drawable.ic_share
            }
            Row(
                modifier = Modifier
                    .weight(if (type == StatisticType.VIEWS) 6f else 2f)
                    .clickable(enabled = type != StatisticType.VIEWS) {
                        onStatClick(type)
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconAndText(icon, statistics[type]?.intValue.toString())
            }
        }
    }
}


@Composable
private fun IconAndText(icon: Int, text: String) {

    Icon(
        painter = painterResource(id = icon),
        contentDescription = null
    )
    Spacer(modifier = Modifier.width(4.dp))
    Text(text, fontSize = 20.sp)
}