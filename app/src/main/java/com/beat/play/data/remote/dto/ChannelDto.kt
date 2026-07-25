package com.beat.play.data.remote.dto

data class ChannelDto(
    val id: String = "",
    val name: String = "",
    val logo: String = "",
    val streamUrl: String = "",
    val categoryId: String = "",
    val language: String = "",
    val isActive: Boolean = true,
    val isPremium: Boolean = false,
    val order: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
) {
    fun toMap(): Map<String, Any?> = mapOf(
        "id" to id,
        "name" to name,
        "logo" to logo,
        "streamUrl" to streamUrl,
        "categoryId" to categoryId,
        "language" to language,
        "isActive" to isActive,
        "isPremium" to isPremium,
        "order" to order,
        "createdAt" to createdAt
    )
}