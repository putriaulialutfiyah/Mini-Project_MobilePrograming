package com.putri0010.miniproject.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Result : Screen("result/{air}") {
        fun createRoute(air: Int): String {
            return "result/$air"
        }
    }
    object About : Screen("about")
}

