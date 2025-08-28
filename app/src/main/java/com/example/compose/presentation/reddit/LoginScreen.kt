package com.example.compose.presentation.reddit

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.compose.R

@Composable
fun LoginScreen(loginClickListener: () -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.redit),
            contentDescription = null,
            modifier = Modifier.size(300.dp)
        )

        Button(
            onClick = { loginClickListener() },
            Modifier
                .border(3.dp, color = Color.Black, shape = CircleShape)
        ) {
            Text(
                modifier = Modifier.padding(3.dp),
                text = "Login to Reddit",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Red,
            )
        }
    }

}