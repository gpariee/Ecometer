package com.ecometer.app.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ecometer.app.data.local.EcometerDatabase
import com.ecometer.app.data.repository.CarbonRepository
import com.ecometer.app.data.repository.LeaderboardRepository
import com.ecometer.app.ui.screens.analytics.AnalyticsScreen
import com.ecometer.app.ui.screens.auth.LoginScreen
import com.ecometer.app.ui.screens.auth.ResetPasswordScreen
import com.ecometer.app.ui.screens.auth.SignUpScreen
import com.ecometer.app.ui.screens.home.HomeScreen
import com.ecometer.app.ui.screens.input.InputScreen
import com.ecometer.app.ui.screens.leaderboard.LeaderboardScreen
import com.ecometer.app.ui.screens.profile.ProfileScreen
import com.ecometer.app.ui.screens.recommendations.RecommendationScreen
import com.ecometer.app.ui.screens.score.ScoreScreen
import com.ecometer.app.ui.screens.splash.SplashScreen

data class BottomNavItem(
    val screen: Screen,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem(Screen.Home, "Home", Icons.Filled.Home, Icons.Outlined.Home),
    BottomNavItem(Screen.Input, "Calculate", Icons.Filled.Calculate, Icons.Outlined.Calculate),
    BottomNavItem(Screen.Leaderboard, "Rank", Icons.Filled.Leaderboard, Icons.Outlined.Leaderboard),
    BottomNavItem(Screen.Analytics, "Analytics", Icons.Filled.Analytics, Icons.Outlined.Analytics),
    BottomNavItem(Screen.Profile, "Profile", Icons.Filled.Person, Icons.Outlined.Person)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EcometerNavigation(
    database: EcometerDatabase
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val repository = remember {
        CarbonRepository(
            database.carbonEntryDao(),
            database.userProfileDao(),
            database.badgeDao(),
            database.carbonTargetDao()
        )
    }
    val leaderboardRepository = remember { LeaderboardRepository() }

    val showBottomBar = currentRoute in listOf(
        Screen.Home.route,
        Screen.Input.route,
        Screen.Leaderboard.route,
        Screen.Analytics.route,
        Screen.Profile.route
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = NavigationBarDefaults.Elevation
                ) {
                    bottomNavItems.forEach { item ->
                        val selected = currentRoute == item.screen.route
                        NavigationBarItem(
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            },
                            label = { Text(item.label) },
                            selected = selected,
                            onClick = {
                                if (currentRoute != item.screen.route) {
                                    navController.navigate(item.screen.route) {
                                        popUpTo(Screen.Home.route) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Splash.route) {
                SplashScreen(
                    onNavigateToLogin = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    },
                    onNavigateToHome = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateToSignUp = {
                        navController.navigate(Screen.SignUp.route)
                    },
                    onNavigateToResetPassword = {
                        navController.navigate(Screen.ResetPassword.route)
                    }
                )
            }

            composable(Screen.SignUp.route) {
                SignUpScreen(
                    repository = repository,
                    onSignUpSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(Screen.ResetPassword.route) {
                ResetPasswordScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(Screen.Home.route) {
                HomeScreen(
                    repository = repository,
                    onNavigateToInput = { navController.navigate(Screen.Input.route) },
                    onNavigateToAnalytics = { navController.navigate(Screen.Analytics.route) },
                    onNavigateToScore = { entryId ->
                        navController.navigate(Screen.Score.createRoute(entryId))
                    }
                )
            }

            composable(Screen.Input.route) {
                InputScreen(
                    repository = repository,
                    onNavigateToScore = { entryId ->
                        navController.navigate(Screen.Score.createRoute(entryId))
                    }
                )
            }

            composable(
                route = Screen.Score.route,
                arguments = listOf(navArgument("entryId") { type = NavType.LongType })
            ) { backStackEntry ->
                val entryId = backStackEntry.arguments?.getLong("entryId") ?: 0L
                ScoreScreen(
                    entryId = entryId,
                    repository = repository,
                    onNavigateToRecommendations = { id ->
                        navController.navigate(Screen.Recommendations.createRoute(id))
                    },
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(
                route = Screen.Recommendations.route,
                arguments = listOf(navArgument("entryId") { type = NavType.LongType })
            ) { backStackEntry ->
                val entryId = backStackEntry.arguments?.getLong("entryId") ?: 0L
                RecommendationScreen(
                    entryId = entryId,
                    repository = repository,
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(Screen.Leaderboard.route) {
                LeaderboardScreen(
                    repository = repository,
                    leaderboardRepository = leaderboardRepository
                )
            }

            composable(Screen.Analytics.route) {
                AnalyticsScreen(repository = repository)
            }

            composable(Screen.Profile.route) {
                ProfileScreen(
                    repository = repository,
                    onLogout = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}
