package com.beat.play.data.repository

import com.beat.play.data.model.User
import com.beat.play.data.remote.firebase.FirebaseAuthSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val authSource: FirebaseAuthSource
) {
    val currentUser: Flow<com.google.firebase.auth.FirebaseUser?> = authSource.currentUser

    suspend fun signInAnonymously(): Result<User> = authSource.signInAnonymously()

    suspend fun getUserRole(): String {
        val uid = authSource.getCurrentUserId() ?: return "user"
        return authSource.getUserRole(uid)
    }

    suspend fun getUserFavorites(): List<String> {
        val uid = authSource.getCurrentUserId() ?: return emptyList()
        return authSource.getUserFavorites(uid)
    }

    suspend fun toggleFavorite(channelId: String): Result<Unit> {
        val uid = authSource.getCurrentUserId() ?: return Result.failure(Exception("Not authenticated"))
        return authSource.toggleFavorite(uid, channelId)
    }

    suspend fun getTotalUsers(): Int = authSource.getTotalUsers()

    fun signOut() = authSource.signOut()
    fun getCurrentUserId(): String? = authSource.getCurrentUserId()
}