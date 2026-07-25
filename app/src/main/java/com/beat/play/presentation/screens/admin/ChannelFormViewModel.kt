package com.beat.play.presentation.screens.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.beat.play.data.model.Channel
import com.beat.play.data.model.Category
import com.beat.play.domain.usecase.AddChannelUseCase
import com.beat.play.domain.usecase.UpdateChannelUseCase
import com.beat.play.data.repository.ChannelRepository
import com.beat.play.data.repository.CategoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChannelFormViewModel @Inject constructor(
    private val addChannelUseCase: AddChannelUseCase,
    private val updateChannelUseCase: UpdateChannelUseCase,
    private val channelRepository: ChannelRepository,
    private val categoryRepository: CategoryRepository
) : ViewModel() {

    private val _channel = MutableStateFlow<Channel?>(null)
    val channel: StateFlow<Channel?> = _channel.asStateFlow()

    val categories: StateFlow<List<Category>> = categoryRepository.getCategories()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    private val _isSaving = MutableStateFlow(false)
    val isSaving: StateFlow<Boolean> = _isSaving.asStateFlow()

    private val _saveSuccess = MutableStateFlow(false)
    val saveSuccess: StateFlow<Boolean> = _saveSuccess.asStateFlow()

    fun loadChannel(channelId: String) {
        viewModelScope.launch {
            channelRepository.getActiveChannels().collect { channels ->
                _channel.value = channels.find { it.id == channelId }
            }
        }
    }

    fun addChannel(channel: Channel) {
        viewModelScope.launch {
            _isSaving.value = true
            val result = addChannelUseCase(channel)
            _isSaving.value = false
            if (result.isSuccess) {
                _saveSuccess.value = true
            }
        }
    }

    fun updateChannel(channel: Channel) {
        viewModelScope.launch {
            _isSaving.value = true
            val result = updateChannelUseCase(channel)
            _isSaving.value = false
            if (result.isSuccess) {
                _saveSuccess.value = true
            }
        }
    }
}
