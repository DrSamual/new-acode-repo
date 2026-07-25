package com.beat.play.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "channels")
data class ChannelEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val logo: String,
    val streamUrl: String,
    val categoryId: String,
    val categoryName: String,
    val language: String,
    val isActive: Boolean,
    val isPremium: Boolean,
    val order: Int,
    val cachedAt: Long = System.currentTimeMillis()
)