package com.beat.play.data.repository

import com.beat.play.data.local.dao.ChannelDao
import com.beat.play.data.local.entity.ChannelEntity
import com.beat.play.data.model.Channel
import com.beat.play.data.remote.firebase.FirebaseChannelSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChannelRepository @Inject constructor(
    private val firebaseSource: FirebaseChannelSource,
    private val channelDao: ChannelDao
) {
    fun getChannels(): Flow<List<Channel>> = firebaseSource.getChannels()

    fun getActiveChannels(): Flow<List<Channel>> = firebaseSource.getActiveChannels()

    fun getChannelsByCategory(categoryId: String): Flow<List<Channel>> =
        firebaseSource.getChannelsByCategory(categoryId)

    fun getChannelCount(): Flow<Int> = firebaseSource.getChannelCount()

    suspend fun cacheChannels(channels: List<Channel>) {
        try {
            channelDao.insertAll(channels.map { it.toEntity() })
        } catch (e: Exception) {
            // Cache failed, ignore
        }
    }

    fun getCachedChannels(): Flow<List<Channel>> =
        channelDao.getActiveChannels().map { list ->
            list.map { it.toModel() }
        }

    private fun Channel.toEntity(): ChannelEntity = ChannelEntity(
        id = id,
        name = name,
        logo = logo,
        streamUrl = streamUrl,
        categoryId = categoryId,
        categoryName = categoryName,
        language = language,
        isActive = isActive,
        isPremium = isPremium,
        order = order,
        createdAt = createdAt
    )

    private fun ChannelEntity.toModel(): Channel = Channel(
        id = id,
        name = name,
        logo = logo,
        streamUrl = streamUrl,
        categoryId = categoryId,
        categoryName = categoryName,
        language = language,
        isActive = isActive,
        isPremium = isPremium,
        order = order,
        createdAt = createdAt
    )
}
