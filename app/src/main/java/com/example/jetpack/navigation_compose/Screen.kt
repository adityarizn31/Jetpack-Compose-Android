package com.example.jetpack.navigation_compose

/**
 * Rute navigasi khusus untuk file-file layar di dalam folder UI:
 * - LoginScreenCase.kt   -> Screen.LOGIN
 * - HomeScreenCase.kt    -> Screen.HOME
 * - ProfileScreenCase.kt -> Screen.PROFILE
 * - TaskHomeScreen.kt    -> Screen.TASK_HOME
 */
object Screen {
    const val LOGIN = "login_screen_case"
    const val HOME = "home_screen_case"
    const val PROFILE = "profile_screen_case"
    const val SETTING = "settings"
    const val TASK_HOME = "task_home_screen"
    const val STUDY_SESSION = "study_session_screen"
    const val ANALYTICS = "analytics_dashboard_screen"
}