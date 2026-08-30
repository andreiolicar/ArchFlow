package com.example.archflow.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.archflow.auth.AuthState
import com.example.archflow.auth.AuthViewModel
import com.example.archflow.ui.detail.DetailScreen
import com.example.archflow.ui.home.HomeScreen
import com.example.archflow.ui.login.LoginScreen
import com.example.archflow.ui.signup.SignupScreen

@Composable
fun AppNavigation(authViewModel: AuthViewModel) {
    val authState by authViewModel.uiState.collectAsState()
    val navController = rememberNavController()

    LaunchedEffect(authState) {
        val currentRoute = navController.currentDestination?.route
        when (authState) {
            is AuthState.Authenticated -> {
                if (currentRoute != AppRoute.Home.route && currentRoute != AppRoute.Detail.route) {
                    navController.navigate(AppRoute.Home.route) {
                        popUpTo(navController.graph.startDestinationId) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }
            is AuthState.Unauthenticated -> {
                if (currentRoute != AppRoute.Login.route && currentRoute != AppRoute.Signup.route) {
                    navController.navigate(AppRoute.Login.route) {
                        popUpTo(navController.graph.startDestinationId) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }
            else -> {}
        }
    }

    val startDestination = if (authState is AuthState.Authenticated) {
        AppRoute.Home.route
    } else {
        AppRoute.Login.route
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(AppRoute.Login.route) {
            LoginScreen(
                authState = authState,
                onLogin = { email, password ->
                    authViewModel.login(email, password)
                },
                onNavigateToSignup = {
                    navController.navigate(AppRoute.Signup.route)
                }
            )
        }
        composable(AppRoute.Signup.route) {
            SignupScreen(
                authState = authState,
                onSignup = { email, password ->
                    authViewModel.signup(email, password)
                },
                onNavigateToLogin = {
                    if (!navController.popBackStack()) {
                        navController.navigate(AppRoute.Login.route) {
                            launchSingleTop = true
                        }
                    }
                }
            )
        }
        composable(AppRoute.Home.route) {
            HomeScreen(
                onSignOut = {
                    authViewModel.signOut()
                },
                onNavigateToDetail = { styleId ->
                    navController.navigate(
                        AppRoute.Detail.createRoute(styleId)
                    )
                }
            )
        }
        composable(AppRoute.Detail.route) { backStackEntry ->
            val styleId = backStackEntry.arguments?.getString("styleId") ?: ""
            DetailScreen(
                styleId = styleId,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
