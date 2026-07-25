package com.beat.play.domain.usecase

import com.beat.play.data.repository.AdminRepository
import javax.inject.Inject

class DeleteChannelUseCase @Inject constructor(
    private val repository: AdminRepository
) {
    suspend operator fun invoke(channelId: String): Result<Unit> =
        repository.deleteChannel(channelId)
}