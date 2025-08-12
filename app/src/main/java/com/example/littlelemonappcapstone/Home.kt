package com.example.littlelemonappcapstone

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelemonappcapstone.ui.theme.gray
import com.example.littlelemonappcapstone.ui.theme.green
import com.example.littlelemonappcapstone.ui.theme.yellow

@Composable
fun Home(onProfileClick: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().statusBarsPadding()
    ) {
        Header(onProfileClick)
        UpperPanel()
    }
}

@Composable
fun Header(onProfileClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {

        Spacer(modifier = Modifier.weight(1f))

        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = "Little Lemon Logo",
            modifier = Modifier
                .size(height = 50.dp, width = 150.dp)
        )

        Image(
            painter = painterResource(R.drawable.profile),
            contentDescription = "Profile Icon",
            modifier = Modifier
                .size(40.dp)
                .padding(start = 30.dp)
                .weight(1f)
                .clip(RoundedCornerShape(50.dp))
                .clickable(
                    onClick = {
                        onProfileClick()
                    }
                )
        )

    }
}

@Composable
fun UpperPanel() {
    Column(
        modifier = Modifier
            .background(color = green)
            .padding(horizontal = 12.dp, vertical = 16.dp)
    ) {
        Text(
            text = "Little Lemon",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            color = yellow
        )

        Text(
            text = "Chicago",
            fontSize = 24.sp,
            color = gray
        )
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .padding(top = 20.dp)
        ) {
            Text(
                text = "We are a family owned Mediterranean restaurant, focused on traditional recipes served with a modern twist.",
                style = MaterialTheme.typography.bodyMedium,
                color = gray,
                modifier = Modifier
                    .padding(bottom = 28.dp, end = 20.dp)
                    .fillMaxWidth(0.6f)
            )
            Image(
                painter = painterResource(id = R.drawable.hero_image),
                contentDescription = "Upper Panel Image",
                modifier = Modifier.clip(RoundedCornerShape(10.dp))
            )
        }
        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(
                containerColor = yellow,
                contentColor = green
            ),
            shape = RoundedCornerShape(4.dp)
        ) {
            Text(
                text = "Order Take Away",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomePreview() {
    Home(onProfileClick = {})
}