package com.beat.play.domain.usecase

import com.beat.play.data.model.Channel
import com.beat.play.data.repository.ChannelRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetChannelsUseCase @Inject constructor(
    private val repository: ChannelRepository
) {
    operator fun invoke(): Flow<List<Channel>> = repository.getActiveChannels()
}