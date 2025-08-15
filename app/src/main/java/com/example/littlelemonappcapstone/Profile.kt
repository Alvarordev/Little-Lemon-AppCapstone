package com.example.littlelemonappcapstone

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelemonappcapstone.ui.theme.dark
import com.example.littlelemonappcapstone.ui.theme.yellow

@Composable
fun Profile(onLogout: () -> Unit) {
    val context = LocalContext.current
    val sharedPreferences = context.getSharedPreferences("userData", Context.MODE_PRIVATE)

    val firstName = sharedPreferences.getString("firstName", null)
    val lastName = sharedPreferences.getString("lastName", null)
    val email = sharedPreferences.getString("email", null)


    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(vertical = 20.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Little Lemon Logo",
            modifier = Modifier
                .fillMaxWidth()
                .size(height = 50.dp, width = 150.dp)
        )

        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = "Personal Information",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                modifier = Modifier.padding(bottom = 25.dp)
            )

            OutlinedTextField(
                value = firstName ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("First Name") },
                modifier = Modifier
                    .fillMaxWidth()
            )


            OutlinedTextField(
                value = lastName ?: "",
                onValueChange = {
                },
                readOnly = true,
                label = { Text("Last name") },
                modifier = Modifier
                    .fillMaxWidth()
            )


            OutlinedTextField(
                value = email ?: "",
                onValueChange = {
                },
                readOnly = true,
                label = { Text("Email") },
                modifier = Modifier
                    .fillMaxWidth()
            )
        }

        Button(
            onClick = {
                with(sharedPreferences.edit()) {
                    clear()
                    apply()
                }

                onLogout()
            },
            colors = ButtonDefaults.buttonColors(yellow),
            elevation = ButtonDefaults.elevatedButtonElevation(4.dp, 4.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp)
        ) {
            Text(text = "Log Out", color = dark)
        }

    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProfilePreview() {
    Profile(onLogout = {})
}