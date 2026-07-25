package com.beat.play.presentation.screens.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.beat.play.data.model.Category
import com.beat.play.data.repository.AdminRepository
import com.beat.play.data.repository.CategoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryAdminViewModel @Inject constructor(
    private val categoryRepository: CategoryRepository,
    private val adminRepository: AdminRepository
) : ViewModel() {

    val categories: StateFlow<List<Category>> = categoryRepository.getCategories()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun addCategory(name: String, icon: String) {
        viewModelScope.launch {
            val order = categories.value.size
            adminRepository.addCategory(
                Category(name = name, icon = icon, order = order)
            )
        }
    }

    fun updateCategory(category: Category) {
        viewModelScope.launch {
            adminRepository.updateCategory(category)
        }
    }

    fun deleteCategory(categoryId: String) {
        viewModelScope.launch {
            adminRepository.deleteCategory(categoryId)
        }
    }
}
