package com.beat.play.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.beat.play.presentation.components.BeatPlayBottomNav
import com.beat.play.presentation.navigation.Screen
import com.beat.play.presentation.screens.admin.*
import com.beat.play.presentation.screens.favorites.FavoritesScreen
import com.beat.play.presentation.screens.home.HomeScreen
import com.beat.play.presentation.screens.player.PlayerScreen
import com.beat.play.presentation.screens.search.SearchScreen
import com.beat.play.presentation.screens.settings.SettingsScreen
import com.beat.play.presentation.screens.splash.SplashScreen
import com.beat.play.presentation.theme.BeatPlayTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        splashScreen.setKeepOnScreenCondition { false }

        setContent {
            BeatPlayTheme(darkTheme = true) {
                BeatPlayApp()
            }
        }
    }
}

@Composable
fun BeatPlayApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: Screen.Home.route

    var showSplash by remember { mutableStateOf(true) }

    if (showSplash) {
        SplashScreen {
            showSplash = false
        }
    } else {
        Scaffold(
            bottomBar = {
                if (currentRoute in listOf(
                        Screen.Home.route,
                        Screen.Favorites.route,
                        Screen.Search.route,
                        Screen.Settings.route
                    )) {
                    BeatPlayBottomNav(
                        currentRoute = currentRoute,
                        onNavigate = { route ->
                            navController.navigate(route) {
                                popUpTo(Screen.Home.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        ) { padding ->
            AppNavigation(
                navController = navController,
                modifier = Modifier.padding(padding)
            )
        }
    }
}

@Composable
fun AppNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onChannelClick = { channelId ->
                    navController.navigate(Screen.Player.createRoute(channelId))
                },
                onAdminClick = {
                    navController.navigate(Screen.AdminDashboard.route)
                }
            )
        }

        composable(Screen.Player.route) { backStackEntry ->
            val channelId = backStackEntry.arguments?.getString("channelId") ?: ""
            PlayerScreen(
                channelId = channelId,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.Favorites.route) {
            FavoritesScreen(
                onChannelClick = { channelId ->
                    navController.navigate(Screen.Player.createRoute(channelId))
                }
            )
        }

        composable(Screen.Search.route) {
            SearchScreen(
                onChannelClick = { channelId ->
                    navController.navigate(Screen.Player.createRoute(channelId))
                }
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(
                onAdminClick = {
                    navController.navigate(Screen.AdminDashboard.route)
                }
            )
        }

        composable(Screen.AdminDashboard.route) {
            AdminDashboardScreen(
                onNavigateToChannels = {
                    navController.navigate(Screen.AdminChannels.route)
                },
                onNavigateToCategories = {
                    navController.navigate(Screen.AdminCategories.route)
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.AdminChannels.route) {
            ChannelListAdminScreen(
                onAddChannel = {
                    navController.navigate(Screen.AdminChannelForm.createRoute())
                },
                onEditChannel = { channelId ->
                    navController.navigate(Screen.AdminChannelForm.createRoute(channelId))
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.AdminChannelForm.route) { backStackEntry ->
            val channelId = backStackEntry.arguments?.getString("channelId")
            ChannelFormScreen(
                channelId = channelId,
                onSaveComplete = { navController.popBackStack() },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.AdminCategories.route) {
            CategoryAdminScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
