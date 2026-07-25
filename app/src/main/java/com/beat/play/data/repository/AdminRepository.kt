package com.beat.play.data.repository

import com.beat.play.data.model.AdminStats
import com.beat.play.data.model.Channel
import com.beat.play.data.model.Category
import com.beat.play.data.remote.firebase.FirebaseChannelSource
import com.beat.play.data.remote.firebase.FirebaseCategorySource
import com.beat.play.data.remote.firebase.FirebaseAuthSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AdminRepository @Inject constructor(
    private val channelSource: FirebaseChannelSource,
    private val categorySource: FirebaseCategorySource,
    private val authSource: FirebaseAuthSource
) {
    suspend fun addChannel(channel: Channel): Result<Unit> =
        channelSource.addChannel(channel)

    suspend fun updateChannel(channel: Channel): Result<Unit> =
        channelSource.updateChannel(channel)

    suspend fun deleteChannel(channelId: String): Result<Unit> =
        channelSource.deleteChannel(channelId)

    suspend fun toggleChannelActive(channelId: String, isActive: Boolean): Result<Unit> =
        channelSource.toggleChannelActive(channelId, isActive)

    suspend fun addCategory(category: Category): Result<Unit> =
        categorySource.addCategory(category)

    suspend fun updateCategory(category: Category): Result<Unit> =
        categorySource.updateCategory(category)

    suspend fun deleteCategory(categoryId: String): Result<Unit> =
        categorySource.deleteCategory(categoryId)

    fun getStats(): Flow<AdminStats> = combine(
        channelSource.getChannelCount(),
        categorySource.getCategoryCount()
    ) { channelCount, categoryCount ->
        AdminStats(
            totalChannels = channelCount,
            totalCategories = categoryCount,
            totalUsers = 0, // Will be fetched separately
            totalFavorites = 0
        )
    }

    suspend fun getTotalUsers(): Int = authSource.getTotalUsers()
}