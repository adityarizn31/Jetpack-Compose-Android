package com.example.jetpack.navigation_compose

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.jetpack.Screen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.LOGIN // Menentukan layar pertama ketika aplikasi dibuka
    ) {
        // Rute yang akan ditampilkan di aplikasi
        composable(Screen.LOGIN) {
            LoginScreen(
                onLoginClick = {
                    navController.navigate(Screen.HOME) {
                        popUpTo(Screen.LOGIN) { inclusive = true } // Digunakan untuk menghapus LoginScreen dari back stack
                    }
                }
            )
        }

        // Rute yang akan ditampilkan di aplikasi
        composable(Screen.HOME) {
            HomeScreen(
                onProfileClick = {
                    navController.navigate(Screen.PROFILE)
                },
                onSettingsClick = {
                    navController.navigate(Screen.SETTING)
                }
            )
        }

        // Rute yang akan ditampilkan di aplikasi
        composable(Screen.PROFILE) {
            ProfileScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // Rute yang akan ditampilkan di aplikasi
        composable(Screen.SETTING) {
            SettingsScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppNavigationPreview() {
    AppNavigation()
}