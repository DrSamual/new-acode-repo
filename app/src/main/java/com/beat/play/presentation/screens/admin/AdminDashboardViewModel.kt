package com.beat.play.presentation.screens.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.beat.play.data.model.AdminStats
import com.beat.play.data.repository.AdminRepository
import com.beat.play.data.repository.AuthRepository
import com.beat.play.domain.usecase.GetAdminStatsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AdminDashboardViewModel @Inject constructor(
    private val getAdminStatsUseCase: GetAdminStatsUseCase,
    private val adminRepository: AdminRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _stats = MutableStateFlow(AdminStats())
    val stats: StateFlow<AdminStats> = _stats.asStateFlow()

    init {
        viewModelScope.launch {
            getAdminStatsUseCase().collect { baseStats ->
                val totalUsers = authRepository.getTotalUsers()
                _stats.value = baseStats.copy(totalUsers = totalUsers)
            }
        }
    }
}
