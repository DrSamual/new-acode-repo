package com.beat.play.data.model

data class Channel(
    val id: String = "",
    val name: String = "",
    val logo: String = "",
    val streamUrl: String = "",
    val categoryId: String = "",
    val categoryName: String = "",
    val language: String = "",
    val isActive: Boolean = true,
    val isPremium: Boolean = false,
    val order: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)