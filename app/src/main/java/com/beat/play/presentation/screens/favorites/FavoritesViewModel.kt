package com.beat.play.presentation.screens.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.beat.play.data.model.Channel
import com.beat.play.data.repository.AuthRepository
import com.beat.play.data.repository.ChannelRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val channelRepository: ChannelRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _favoriteIds = MutableStateFlow<List<String>>(emptyList())
    
    init {
        viewModelScope.launch {
            val ids = authRepository.getUserFavorites()
            _favoriteIds.value = ids
            _isLoading.value = false
        }
    }

    val favorites: StateFlow<List<Channel>> = combine(
        channelRepository.getActiveChannels(),
        _favoriteIds
    ) { channels, favoriteIds ->
        channels.filter { it.id in favoriteIds }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun removeFavorite(channelId: String) {
        viewModelScope.launch {
            authRepository.toggleFavorite(channelId)
            val updatedIds = authRepository.getUserFavorites()
            _favoriteIds.value = updatedIds
        }
    }
}
