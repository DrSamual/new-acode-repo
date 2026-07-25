package com.beat.play.domain.usecase

import com.beat.play.data.repository.FavoriteRepository
import javax.inject.Inject

class ToggleFavoriteUseCase @Inject constructor(
    private val repository: FavoriteRepository
) {
    suspend operator fun invoke(channelId: String) {
        repository.toggleFavorite(channelId)
    }
}