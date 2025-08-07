package com.example.compose.ui.theme

import androidx.compose.foundation.ExperimentalFoundationApi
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.compose.FavouriteViewModel
import com.example.compose.NewsFeedViewModel
import com.example.compose.ProfileViewModel
import com.example.compose.R
import com.example.compose.domain.FeedPost
import com.example.compose.domain.StatisticItem
import com.example.compose.domain.StatisticType
import com.example.compose.navigation.AppNavGraph
import com.example.compose.navigation.Screen
import com.example.compose.navigation.rememberNavigationState


@Preview
@Composable
private fun Preview() {
    //val viewModel = MainViewModel()
    //MyScreen(viewModel)
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun MyScreen() {

    MainScreen()
}


@Composable
private fun MainScreen() {
    val navigationState = rememberNavigationState()

    val homeViewModel: NewsFeedViewModel = viewModel()
    val favouriteViewModel: FavouriteViewModel = viewModel()
    val profileViewModel: ProfileViewModel = viewModel()

    val homeState by homeViewModel.screenState.collectAsState()
    val favouriteCount by favouriteViewModel.count.collectAsState()
    val profileCount by profileViewModel.count.collectAsState()

    val commentsToPost = remember { mutableStateOf<FeedPost?>(null) }


    Scaffold(
        bottomBar = {
            NavigationBar {

                val navBackStackEntry by navigationState.navHostController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                val items = listOf(
                    NavigationItem.Home,
                    NavigationItem.Favourite,
                    NavigationItem.Profile
                )

                items.forEach { item ->
                    val selected = navBackStackEntry?.destination?.hierarchy?.any {
                        it.route == item.screen.route
                    } ?: false
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navigationState.navigateTo(route = item.screen.route)
                        },
                        icon = { Icon(item.icon, contentDescription = null) },
                        label = { Text(stringResource(item.titleResId)) }
                    )
                }
            }
        }
    ) { padding ->

        AppNavGraph(
            navController = navigationState.navHostController,
            favouriteScreenContent = {
                TextCounter("Favourite", favouriteCount) {
                    favouriteViewModel.increment()
                }
            },
            profileScreenContent = {
                TextCounter("Profile", profileCount) {
                    profileViewModel.increment()
                }
            },
            newsFeedScreenContent = {
                when (homeState) {
                    is HomeScreenState.Posts -> {
                        val posts = (homeState as HomeScreenState.Posts).posts
                        LazyColumn(modifier = Modifier.padding(padding)) {
                            items(posts, key = { it.id }) { post ->
                                VkNewsCard(
                                    feedPost = post,
                                    onStatisticClick = { type ->
                                        homeViewModel.onStatisticClick(post.id, type)
                                    },
                                    onCommentsClick = {
                                        commentsToPost.value = post
                                        navigationState.navigateToComments()
                                    }
                                )
                            }
                        }

                    }

                    is HomeScreenState.Initial -> {
                        Text("Loading...")
                    }
                }
            },
            commentsScreenContent = {
                CommentsScreen(
                    feedPost = commentsToPost.value!!,
                    onBack = {
                        navigationState.navHostController.popBackStack()
                    }
                )
            }

        )
    }
}


@Composable
private fun TextCounter(name: String, count: Int, onClick: () -> Unit) {
    Text(
        modifier = Modifier
            .padding(50.dp)
            .clickable { onClick() },
        text = "$name Count: $count",
        color = Color.Black
    )
}


@Composable
fun VkNewsCard(
    feedPost: FeedPost,
    onStatisticClick: (StatisticType) -> Unit,
    onCommentsClick: () -> Unit,
) {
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
            statisticItems = feedPost.statistic,
            onStatClick = onStatisticClick,
            onCommentsClick = onCommentsClick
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
    statisticItems: List<StatisticItem>,
    onStatClick: (StatisticType) -> Unit,
    onCommentsClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp)
    ) {
        statisticItems.forEach { item ->
            val icon = when (item.statisticType) {
                StatisticType.VIEWS -> R.drawable.ic_views_count
                StatisticType.LIKES -> R.drawable.ic_like
                StatisticType.COMMENTS -> R.drawable.ic_comment
                StatisticType.SHARES -> R.drawable.ic_share
            }

            Row(
                modifier = Modifier
                    .weight(if (item.statisticType == StatisticType.VIEWS) 6f else 2f)
                    .clickable {
                        if (item.statisticType == StatisticType.COMMENTS) {
                            onCommentsClick()
                        } else {
                            onStatClick(item.statisticType)
                        }
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconAndText(icon, item.count.toString())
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