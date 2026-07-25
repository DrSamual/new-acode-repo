package com.beat.play.presentation.screens.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.beat.play.data.model.Channel
import com.beat.play.data.repository.AdminRepository
import com.beat.play.domain.usecase.GetChannelsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChannelListAdminViewModel @Inject constructor(
    private val getChannelsUseCase: GetChannelsUseCase,
    private val adminRepository: AdminRepository
) : ViewModel() {

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    val channels: StateFlow<List<Channel>> = getChannelsUseCase()
        .onEach { _isLoading.value = false }
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun deleteChannel(channelId: String) {
        viewModelScope.launch {
            adminRepository.deleteChannel(channelId)
        }
    }

    fun toggleActive(channelId: String, isActive: Boolean) {
        viewModelScope.launch {
            adminRepository.toggleChannelActive(channelId, isActive)
        }
    }
}
