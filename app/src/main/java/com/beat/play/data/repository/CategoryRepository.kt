package com.beat.play.data.repository

import com.beat.play.data.model.Category
import com.beat.play.data.remote.firebase.FirebaseCategorySource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CategoryRepository @Inject constructor(
    private val firebaseSource: FirebaseCategorySource
) {
    fun getCategories(): Flow<List<Category>> = firebaseSource.getCategories()
    fun getCategoryCount(): Flow<Int> = firebaseSource.getCategoryCount()
}