package com.example.compose.ui.theme

import androidx.compose.foundation.Image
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
        VkNewsCard()
    }
}


@Composable
private fun VkNewsCard() {
    Card {
        Spacer(modifier = Modifier.height(15.dp))

        PostCard()

        Text("Lorem bla bla bla", fontSize = 20.sp, modifier = Modifier.padding(6.dp))
        Image(
            painter = painterResource(id = R.drawable.post_content_image),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .padding(6.dp),
            contentScale = ContentScale.FillWidth
        )

        Statistics()
    }

}

@Composable
private fun PostCard() {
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
            painter = painterResource(id = R.drawable.post_comunity_thumbnail),
            contentDescription = null
        )
        Spacer(modifier = Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = "kicked", fontSize = 15.sp)
            Text(text = "14:00", fontSize = 10.sp)
        }
        Image(
            imageVector = Icons.Rounded.MoreVert,
            contentDescription = null
        )
    }
}

@Composable
private fun Statistics() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp)
    ) {
        Row(modifier = Modifier.weight(6f)) {
            IconAndText(R.drawable.ic_views_count, "916")
        }
        Row(modifier = Modifier.weight(2f)) {
            IconAndText(R.drawable.ic_like, "7")
        }
        Row(modifier = Modifier.weight(2f)) {
            IconAndText(R.drawable.ic_comment, "8")
        }
        Row(modifier = Modifier.weight(2f)) {
            IconAndText(R.drawable.ic_share, "23")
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