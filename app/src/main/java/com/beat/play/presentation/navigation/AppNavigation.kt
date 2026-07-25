package com.beat.play.presentation.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Home : Screen("home")
    data object Player : Screen("player/{channelId}") {
        fun createRoute(channelId: String) = "player/$channelId"
    }
    data object Favorites : Screen("favorites")
    data object Search : Screen("search")
    data object Settings : Screen("settings")
    data object AdminDashboard : Screen("admin_dashboard")
    data object AdminChannels : Screen("admin_channels")
    data object AdminChannelForm : Screen("admin_channel_form?channelId={channelId}") {
        fun createRoute(channelId: String = "") = 
            if (channelId.isEmpty()) "admin_channel_form" 
            else "admin_channel_form?channelId=$channelId"
    }
    data object AdminCategories : Screen("admin_categories")
}

object BottomNavItem {
    val items = listOf(
        Screen.Home,
        Screen.Favorites,
        Screen.Search,
        Screen.Settings
    )
}
