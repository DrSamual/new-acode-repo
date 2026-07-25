package com.beat.play.data.remote.firebase

import com.beat.play.data.model.User
import com.beat.play.data.remote.dto.UserDto
import com.beat.play.utils.Constants
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseAuthSource @Inject constructor(
    private val auth: FirebaseAuth,
    private val database: FirebaseDatabase
) {
    private val usersRef = database.getReference(Constants.USERS_REF)

    private val _currentUser = MutableStateFlow<FirebaseUser?>(auth.currentUser)
    val currentUser: Flow<FirebaseUser?> = _currentUser.asStateFlow()

    init {
        auth.addAuthStateListener { firebaseAuth ->
            _currentUser.value = firebaseAuth.currentUser
        }
    }

    suspend fun signInAnonymously(): Result<User> {
        return try {
            // Check if already signed in
            auth.currentUser?.let { existingUser ->
                return Result.success(
                    User(
                        uid = existingUser.uid,
                        email = existingUser.email,
                        name = existingUser.displayName,
                        photoUrl = existingUser.photoUrl?.toString()
                    )
                )
            }

            val result = auth.signInAnonymously().await()
            val firebaseUser = result.user ?: return Result.failure(Exception("Authentication failed"))

            val user = User(
                uid = firebaseUser.uid,
                email = firebaseUser.email,
                name = firebaseUser.displayName,
                photoUrl = firebaseUser.photoUrl?.toString()
            )

            // Save user to database with try-catch
            try {
                usersRef.child(firebaseUser.uid).setValue(user.toDto().toMap()).await()
            } catch (e: Exception) {
                // Database write failed but auth succeeded
            }

            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getUserRole(uid: String): String {
        return try {
            val snapshot = usersRef.child(uid).child("role").get().await()
            snapshot.getValue(String::class.java) ?: "user"
        } catch (e: Exception) {
            "user"
        }
    }

    suspend fun updateUserRole(uid: String, role: String): Result<Unit> {
        return try {
            usersRef.child(uid).child("role").setValue(role).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getUserFavorites(uid: String): List<String> {
        return try {
            val snapshot = usersRef.child(uid).child("favorites").get().await()
            snapshot.children.mapNotNull { it.getValue(String::class.java) }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun toggleFavorite(uid: String, channelId: String): Result<Unit> {
        return try {
            val snapshot = usersRef.child(uid).child("favorites").get().await()
            val favorites = snapshot.children.mapNotNull { it.getValue(String::class.java) }.toMutableList()

            if (favorites.contains(channelId)) {
                favorites.remove(channelId)
            } else {
                favorites.add(channelId)
            }

            usersRef.child(uid).child("favorites").setValue(favorites).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTotalUsers(): Int {
        return try {
            val snapshot = usersRef.get().await()
            snapshot.childrenCount.toInt()
        } catch (e: Exception) {
            0
        }
    }

    fun signOut() {
        auth.signOut()
    }

    fun getCurrentUserId(): String? = auth.currentUser?.uid

    private fun User.toDto(): UserDto = UserDto(
        uid = uid,
        email = email,
        name = name,
        photoUrl = photoUrl,
        role = role,
        favorites = favorites,
        createdAt = createdAt
    )
}
