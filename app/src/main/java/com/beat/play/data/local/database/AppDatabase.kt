package com.beat.play.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.beat.play.data.local.dao.ChannelDao
import com.beat.play.data.local.dao.FavoriteDao
import com.beat.play.data.local.entity.ChannelEntity
import com.beat.play.data.local.entity.FavoriteEntity

@Database(
    entities = [ChannelEntity::class, FavoriteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun channelDao(): ChannelDao
    abstract fun favoriteDao(): FavoriteDao
}