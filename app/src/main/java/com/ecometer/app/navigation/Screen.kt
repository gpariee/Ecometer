package com.ecometer.app.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object SignUp : Screen("signup")
    object ResetPassword : Screen("reset_password")
    object Home : Screen("home")
    object Input : Screen("input")
    object Score : Screen("score/{entryId}") {
        fun createRoute(entryId: Long) = "score/$entryId"
    }
    object Recommendations : Screen("recommendations/{entryId}") {
        fun createRoute(entryId: Long) = "recommendations/$entryId"
    }
    object Leaderboard : Screen("leaderboard")
    object Analytics : Screen("analytics")
    object Profile : Screen("profile")
}
