package com.jaap.navigationcompose.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jaap.navigationcompose.screen.DetailScreen
import com.jaap.navigationcompose.screen.HomeScreen

@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "Home") {
        composable(route = "Home") {
            HomeScreen(navController)
        }
        composable(route = "Detail") {
            DetailScreen()
        }
    }
}