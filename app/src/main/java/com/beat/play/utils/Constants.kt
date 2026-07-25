package com.beat.play.utils

object Constants {
    const val DATABASE_NAME = "beatplay_database"
    const val CHANNELS_REF = "channels"
    const val CATEGORIES_REF = "categories"
    const val USERS_REF = "users"

    const val ROLE_USER = "user"
    const val ROLE_ADMIN = "admin"
    const val ROLE_SUPER_ADMIN = "super_admin"

    const val SPLASH_DURATION = 2000L

    const val PLAYER_SEEK_BACK_MS = 10000L
    const val PLAYER_SEEK_FORWARD_MS = 10000L

    val DEFAULT_CATEGORIES = listOf(
        "Bangla", "Sports", "News", "Entertainment", 
        "Kids", "Religious", "Music", "Movies"
    )

    val DEFAULT_LANGUAGES = listOf(
        "Bengali", "English", "Hindi", "Urdu", "Arabic"
    )
}