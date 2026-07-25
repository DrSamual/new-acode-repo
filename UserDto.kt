package com.beat.play.data.remote.dto

data class UserDto(
    val uid: String = "",
    val email: String? = null,
    val name: String? = null,
    val photoUrl: String? = null,
    val role: String = "user",
    val favorites: List<String> = emptyList(),
    val createdAt: Long = System.currentTimeMillis()
) {
    fun toMap(): Map<String, Any?> = mapOf(
        "uid" to uid,
        "email" to email,
        "name" to name,
        "photoUrl" to photoUrl,
        "role" to role,
        "favorites" to favorites,
        "createdAt" to createdAt
    )
}