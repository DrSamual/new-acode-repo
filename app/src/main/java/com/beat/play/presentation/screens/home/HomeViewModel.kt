package com.beat.play.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.beat.play.data.model.Channel
import com.beat.play.data.model.Category
import com.beat.play.domain.usecase.GetChannelsUseCase
import com.beat.play.domain.usecase.GetCategoriesUseCase
import com.beat.play.domain.usecase.ToggleFavoriteUseCase
import com.beat.play.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getChannelsUseCase: GetChannelsUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _selectedCategory = MutableStateFlow("all")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _isAdmin = MutableStateFlow(false)
    val isAdmin: StateFlow<Boolean> = _isAdmin.asStateFlow()

    val channels: StateFlow<List<Channel>> = combine(
        getChannelsUseCase(),
        _selectedCategory
    ) { allChannels, category ->
        _isLoading.value = false
        if (category == "all") allChannels
        else allChannels.filter { it.categoryId == category }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val categories: StateFlow<List<Category>> = getCategoriesUseCase()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    init {
        viewModelScope.launch {
            try {
                authRepository.signInAnonymously()
                val role = authRepository.getUserRole()
                _isAdmin.value = role == "admin" || role == "super_admin"
            } catch (e: Exception) {
                // Auth failed, continue as guest
                _isAdmin.value = false
            }
        }
    }

    fun selectCategory(categoryId: String) {
        _selectedCategory.value = categoryId
    }

    fun toggleFavorite(channelId: String) {
        viewModelScope.launch {
            try {
                toggleFavoriteUseCase(channelId)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}
