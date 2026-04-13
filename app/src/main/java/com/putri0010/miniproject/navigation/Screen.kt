package com.putri0010.miniproject.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Result : Screen("result")
    object About : Screen("about")
}

