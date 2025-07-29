package com.example.compose.ui.theme

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose.MainViewModel
import com.example.compose.R

@Composable
fun LogoWithPosts(viewModel: MainViewModel) {
    Log.d("123456", "LogoWithPosts")
    val isFollowed = viewModel.isFollowing.observeAsState(false)

    Card(
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(3.dp, Color.Black),
        colors = CardColors(
            containerColor = Color.White,
            contentColor = Color.Unspecified,
            disabledContainerColor = Color.White,
            disabledContentColor = Color.White
        ),
        modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth()
    ) {
        Log.d("123456", "Card")

        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_background),
                    contentDescription = "Profile",
                    modifier = Modifier
                        .size(70.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TwoBoxes("11", "posts")
                    TwoBoxes("123", "followers")
                    TwoBoxes("111", "following")
                }
            }

            Column(
                modifier = Modifier.padding(top = 12.dp)
            ) {
                Text(
                    text = "Instagram",
                    fontFamily = FontFamily.Cursive,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "link................................",
                    fontSize = 14.sp
                )
                Text(
                    text = "#YoursToMake",
                    fontWeight = FontWeight.SemiBold
                )
                Button(
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isFollowed.value) {
                            Color.Yellow.copy(alpha = 0.5f)
                        } else {
                            Color.Black
                        }
                    ),
                    onClick = { viewModel.changeFollowState() }
                ) {
                    Log.d("123456", "Button")

                    Text(text = if (isFollowed.value) "Unfollow" else "Follow")
                }
            }
        }
    }
}



@Composable
private fun TwoBoxes(count: String, name: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = count, fontSize = 20.sp, fontFamily = FontFamily.Cursive)
        Text(
            name,
            modifier = Modifier.padding(top = 4.dp),
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLogoWithPosts() {
    //LogoWithPosts()
}