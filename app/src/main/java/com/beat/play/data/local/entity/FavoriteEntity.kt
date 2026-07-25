package com.beat.play.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey
    val channelId: String,
    val addedAt: Long = System.currentTimeMillis()
)