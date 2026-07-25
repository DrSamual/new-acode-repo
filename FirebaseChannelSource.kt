package com.beat.play.data.remote.firebase

import com.beat.play.data.model.Channel
import com.beat.play.data.remote.dto.ChannelDto
import com.beat.play.utils.Constants
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseChannelSource @Inject constructor(
    private val database: FirebaseDatabase
) {
    private val channelsRef = database.getReference(Constants.CHANNELS_REF)

    fun getChannels(): Flow<List<Channel>> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val channels = snapshot.children.mapNotNull { child ->
                    child.getValue(ChannelDto::class.java)?.toChannel()
                }.sortedBy { it.order }
                trySend(channels)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        channelsRef.addValueEventListener(listener)
        awaitClose { channelsRef.removeEventListener(listener) }
    }

    fun getActiveChannels(): Flow<List<Channel>> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val channels = snapshot.children.mapNotNull { child ->
                    child.getValue(ChannelDto::class.java)?.toChannel()
                }.filter { it.isActive }.sortedBy { it.order }
                trySend(channels)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        channelsRef.addValueEventListener(listener)
        awaitClose { channelsRef.removeEventListener(listener) }
    }

    fun getChannelsByCategory(categoryId: String): Flow<List<Channel>> = callbackFlow {
        val query = channelsRef.orderByChild("categoryId").equalTo(categoryId)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val channels = snapshot.children.mapNotNull { child ->
                    child.getValue(ChannelDto::class.java)?.toChannel()
                }.filter { it.isActive }.sortedBy { it.order }
                trySend(channels)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        query.addValueEventListener(listener)
        awaitClose { query.removeEventListener(listener) }
    }

    suspend fun addChannel(channel: Channel): Result<Unit> {
        return try {
            val id = channelsRef.push().key ?: return Result.failure(Exception("Failed to generate key"))
            val channelWithId = channel.copy(id = id)
            channelsRef.child(id).setValue(channelWithId.toDto().toMap()).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateChannel(channel: Channel): Result<Unit> {
        return try {
            channelsRef.child(channel.id).setValue(channel.toDto().toMap()).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteChannel(channelId: String): Result<Unit> {
        return try {
            channelsRef.child(channelId).removeValue().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun toggleChannelActive(channelId: String, isActive: Boolean): Result<Unit> {
        return try {
            channelsRef.child(channelId).child("isActive").setValue(isActive).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getChannelCount(): Flow<Int> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                trySend(snapshot.childrenCount.toInt())
            }
            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        channelsRef.addValueEventListener(listener)
        awaitClose { channelsRef.removeEventListener(listener) }
    }

    private fun ChannelDto.toChannel(): Channel = Channel(
        id = id,
        name = name,
        logo = logo,
        streamUrl = streamUrl,
        categoryId = categoryId,
        language = language,
        isActive = isActive,
        isPremium = isPremium,
        order = order,
        createdAt = createdAt
    )

    private fun Channel.toDto(): ChannelDto = ChannelDto(
        id = id,
        name = name,
        logo = logo,
        streamUrl = streamUrl,
        categoryId = categoryId,
        language = language,
        isActive = isActive,
        isPremium = isPremium,
        order = order,
        createdAt = createdAt
    )
}