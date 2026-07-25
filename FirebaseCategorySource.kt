package com.beat.play.data.remote.firebase

import com.beat.play.data.model.Category
import com.beat.play.data.remote.dto.CategoryDto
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
class FirebaseCategorySource @Inject constructor(
    private val database: FirebaseDatabase
) {
    private val categoriesRef = database.getReference(Constants.CATEGORIES_REF)

    fun getCategories(): Flow<List<Category>> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val categories = snapshot.children.mapNotNull { child ->
                    child.getValue(CategoryDto::class.java)?.toCategory()
                }.sortedBy { it.order }
                trySend(categories)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        categoriesRef.addValueEventListener(listener)
        awaitClose { categoriesRef.removeEventListener(listener) }
    }

    suspend fun addCategory(category: Category): Result<Unit> {
        return try {
            val id = categoriesRef.push().key ?: return Result.failure(Exception("Failed to generate key"))
            val categoryWithId = category.copy(id = id)
            categoriesRef.child(id).setValue(categoryWithId.toDto().toMap()).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateCategory(category: Category): Result<Unit> {
        return try {
            categoriesRef.child(category.id).setValue(category.toDto().toMap()).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteCategory(categoryId: String): Result<Unit> {
        return try {
            categoriesRef.child(categoryId).removeValue().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getCategoryCount(): Flow<Int> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                trySend(snapshot.childrenCount.toInt())
            }
            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        categoriesRef.addValueEventListener(listener)
        awaitClose { categoriesRef.removeEventListener(listener) }
    }

    private fun CategoryDto.toCategory(): Category = Category(
        id = id,
        name = name,
        icon = icon,
        order = order
    )

    private fun Category.toDto(): CategoryDto = CategoryDto(
        id = id,
        name = name,
        icon = icon,
        order = order
    )
}