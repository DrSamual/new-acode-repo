package com.beat.play.domain.usecase

import com.beat.play.data.model.Channel
import com.beat.play.data.repository.AdminRepository
import javax.inject.Inject

class UpdateChannelUseCase @Inject constructor(
    private val repository: AdminRepository
) {
    suspend operator fun invoke(channel: Channel): Result<Unit> =
        repository.updateChannel(channel)
}