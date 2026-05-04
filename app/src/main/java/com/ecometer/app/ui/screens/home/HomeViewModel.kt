package com.ecometer.app.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ecometer.app.data.local.entity.CarbonEntry
import com.ecometer.app.data.local.entity.CarbonTarget
import com.ecometer.app.data.local.entity.UserProfile
import com.ecometer.app.data.repository.CarbonRepository
import com.ecometer.app.domain.GamificationManager
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class HomeUiState(
    val profile: UserProfile? = null,
    val latestEntry: CarbonEntry? = null,
    val activeTarget: CarbonTarget? = null,
    val recentEntries: List<CarbonEntry> = emptyList(),
    val isLoading: Boolean = true,
    val levelTitle: String = "Eco Beginner"
)

class HomeViewModel(private val repository: CarbonRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            repository.getProfile().collect { profile ->
                _uiState.update {
                    it.copy(
                        profile = profile,
                        levelTitle = GamificationManager.getLevelTitle(profile?.currentLevel ?: 1)
                    )
                }
            }
        }
        viewModelScope.launch {
            repository.getRecentEntries(5).collect { entries ->
                _uiState.update {
                    it.copy(
                        recentEntries = entries,
                        latestEntry = entries.firstOrNull(),
                        isLoading = false
                    )
                }
            }
        }
        viewModelScope.launch {
            repository.getActiveTarget().collect { target ->
                _uiState.update { it.copy(activeTarget = target) }
            }
        }
    }
}
