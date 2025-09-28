package com.example.e_court


import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.e_court.pages.FirstViewScreen
import com.example.e_court.pages.LoginScreen
import com.example.e_court.pages.LandingScreen
import com.example.e_court.pages.ProfileScreen

@Composable
fun ECourtNavGraph(navController: NavHostController) {
    NavHost(navController, startDestination = "firstview") {
        composable("firstview") {
            FirstViewScreen(navController)
        }
        composable("login") {
            LoginScreen(navController)
        }
        composable("landing") {
            LandingScreen()
        }
        composable("profile") {
            ProfileScreen()
        }
    }
}
