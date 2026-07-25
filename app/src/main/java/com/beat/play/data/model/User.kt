package com.beat.play.data.model

data class User(
    val uid: String = "",
    val email: String? = null,
    val name: String? = null,
    val photoUrl: String? = null,
    val role: String = "user",
    val favorites: List<String> = emptyList(),
    val createdAt: Long = System.currentTimeMillis()
) {
    val isAdmin: Boolean get() = role == "admin" || role == "super_admin"
    val isSuperAdmin: Boolean get() = role == "super_admin"
}