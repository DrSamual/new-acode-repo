package com.beat.play.data.remote.dto

data class CategoryDto(
    val id: String = "",
    val name: String = "",
    val icon: String = "",
    val order: Int = 0
) {
    fun toMap(): Map<String, Any?> = mapOf(
        "id" to id,
        "name" to name,
        "icon" to icon,
        "order" to order
    )
}