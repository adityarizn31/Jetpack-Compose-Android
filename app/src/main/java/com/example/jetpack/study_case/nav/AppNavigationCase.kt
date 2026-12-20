package com.example.jetpack.study_case.nav

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.jetpack.navigation_compose.Screen
import com.example.jetpack.study_case.ui.HomeScreenCase
import com.example.jetpack.study_case.ui.LoginScreenCase
import com.example.jetpack.study_case.ui.ProfileScreenCase
import com.example.jetpack.study_case.ui.TaskHomeScreen

@Composable
fun AppNavigationCase() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.LOGIN
    ) {
        // 1. Rute Halaman Login
        composable(Screen.LOGIN) {
            LoginScreenCase(
                onLoginClick = {
                    navController.navigate(Screen.HOME) {
                        popUpTo(Screen.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        // 2. Rute Halaman Home Dashboard
        composable(Screen.HOME) {
            HomeScreenCase(
                onTaskClick = {
                    navController.navigate(Screen.STUDY_CASE)
                },
                onProfileClick = {
                    navController.navigate(Screen.PROFILE)
                }
            )
        }

        // 3. Rute Halaman Profile
        composable(Screen.PROFILE) {
            ProfileScreenCase(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // 4. Rute Halaman Task Manager (Daftar & Kelola Tugas)
        composable(Screen.STUDY_CASE) {
            TaskHomeScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppNavigationCasePreview() {
    AppNavigationCase()
}