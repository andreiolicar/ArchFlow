package com.example.archflow.navigation

sealed class AppRoute(val route: String) {
    data object Login : AppRoute("login")
    data object Signup : AppRoute("signup")
    data object Home : AppRoute("home")
    data object Detail : AppRoute("detail/{styleId}") {
        fun createRoute(styleId: String): String = "detail/$styleId"
    }
}
