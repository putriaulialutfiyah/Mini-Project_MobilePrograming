package com.putri0010.miniproject.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.putri0010.miniproject.ui.theme.screen.AboutScreen
import com.putri0010.miniproject.ui.theme.screen.MainScreen
import com.putri0010.miniproject.ui.theme.screen.ResultScreen

@Composable
fun NavGraph(navController: NavHostController = rememberNavController()) {

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            MainScreen(navController)
        }

        composable(Screen.Result.route) { backStackEntry ->
            val air = backStackEntry.arguments?.getString("air")?.toIntOrNull() ?: 0
            ResultScreen(navController, air)
        }

        composable(Screen.About.route) {
            AboutScreen(navController)
        }
    }

}