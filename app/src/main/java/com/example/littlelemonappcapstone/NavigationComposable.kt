package com.example.littlelemonappcapstone

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun Navigation(navController: NavHostController, database: AppDatabase) {
    val context = LocalContext.current
    val sharedPreferences = context.getSharedPreferences("userData", Context.MODE_PRIVATE)

    val firstName = sharedPreferences.getString("firstName", null)
    val lastName = sharedPreferences.getString("lastName", null)
    val email = sharedPreferences.getString("email", null)

    val startDestination = if (firstName != null && lastName != null && email != null) {
        Home.route
    } else {
        Onboarding.route
    }

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Home.route) {
            Home(
                onProfileClick = {
                    navController.navigate(Profile.route)
                },
                database = database
            )
        }

        composable(Onboarding.route) {
            OnBoarding(
                onRegister = { navController.navigate(Home.route) },
            )
        }

        composable(Profile.route) {
            Profile(
                onLogout = {navController.navigate(Onboarding.route)}
            )
        }
    }
}