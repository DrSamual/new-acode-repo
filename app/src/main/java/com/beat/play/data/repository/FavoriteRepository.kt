package com.beat.play.data.repository

import com.beat.play.data.local.dao.FavoriteDao
import com.beat.play.data.local.entity.FavoriteEntity
import com.beat.play.data.remote.firebase.FirebaseAuthSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FavoriteRepository @Inject constructor(
    private val favoriteDao: FavoriteDao,
    private val authSource: FirebaseAuthSource
) {
    fun getFavoriteIds(): Flow<List<String>> = favoriteDao.getFavoriteChannelIds()

    fun isFavorite(channelId: String): Flow<Boolean> = favoriteDao.isFavorite(channelId)

    suspend fun toggleFavorite(channelId: String) {
        val uid = authSource.getCurrentUserId() ?: return
        val isFav = favoriteDao.isFavorite(channelId).let { it }
        authSource.toggleFavorite(uid, channelId)
        // Local cache update
        try {
            val snapshot = favoriteDao.getFavoriteChannelIds()
        } catch (e: Exception) {
            // Handle error
        }
    }

    suspend fun addFavorite(channelId: String) {
        favoriteDao.insertFavorite(FavoriteEntity(channelId))
    }

    suspend fun removeFavorite(channelId: String) {
        favoriteDao.deleteFavorite(channelId)
    }
}