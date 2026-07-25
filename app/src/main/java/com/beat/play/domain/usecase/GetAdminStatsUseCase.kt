package com.beat.play.domain.usecase

import com.beat.play.data.model.AdminStats
import com.beat.play.data.repository.AdminRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAdminStatsUseCase @Inject constructor(
    private val repository: AdminRepository
) {
    operator fun invoke(): Flow<AdminStats> = repository.getStats()
}