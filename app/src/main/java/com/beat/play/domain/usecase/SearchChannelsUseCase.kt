package com.beat.play.domain.usecase

import com.beat.play.data.model.Channel
import com.beat.play.data.repository.ChannelRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SearchChannelsUseCase @Inject constructor(
    private val repository: ChannelRepository
) {
    operator fun invoke(query: String): Flow<List<Channel>> {
        return repository.getActiveChannels().map { channels ->
            if (query.isBlank()) channels
            else channels.filter {
                it.name.contains(query, ignoreCase = true) ||
                it.categoryName.contains(query, ignoreCase = true) ||
                it.language.contains(query, ignoreCase = true)
            }
        }
    }
}