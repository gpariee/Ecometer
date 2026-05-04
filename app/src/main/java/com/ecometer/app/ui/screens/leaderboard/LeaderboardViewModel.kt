package com.ecometer.app.ui.screens.leaderboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ecometer.app.data.local.entity.UserProfile
import com.ecometer.app.data.repository.CarbonRepository
import com.ecometer.app.data.repository.LeaderboardRepository
import com.ecometer.app.domain.model.LeaderboardEntry
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class LeaderboardUiState(
    val entries: List<LeaderboardEntry> = emptyList(),
    val profile: UserProfile? = null,
    val userRank: Int? = null,
    val isLoading: Boolean = true,
    val selectedTab: Int = 0 // 0 = lowest footprint, 1 = top improvers
)

class LeaderboardViewModel(
    private val repository: CarbonRepository,
    private val leaderboardRepository: LeaderboardRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(LeaderboardUiState())
    val uiState: StateFlow<LeaderboardUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            repository.getProfile().collect { profile ->
                _uiState.update { it.copy(profile = profile) }
            }
        }
        viewModelScope.launch {
            leaderboardRepository.getLeaderboard().collect { entries ->
                _uiState.update {
                    it.copy(entries = entries, isLoading = false)
                }
            }
        }
    }

    fun setTab(tab: Int) {
        _uiState.update { state ->
            val sorted = if (tab == 1) {
                state.entries.sortedByDescending { it.improvementPercent }
                    .mapIndexed { i, e -> e.copy(rank = i + 1) }
            } else {
                state.entries.sortedBy { it.score }
                    .mapIndexed { i, e -> e.copy(rank = i + 1) }
            }
            state.copy(selectedTab = tab, entries = sorted)
        }
    }
}
