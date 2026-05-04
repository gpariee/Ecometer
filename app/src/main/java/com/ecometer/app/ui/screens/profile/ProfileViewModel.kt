package com.ecometer.app.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ecometer.app.data.local.entity.Badge
import com.ecometer.app.data.local.entity.UserProfile
import com.ecometer.app.data.repository.CarbonRepository
import com.ecometer.app.domain.GamificationManager
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class ProfileUiState(
    val profile: UserProfile? = null,
    val badges: List<Badge> = emptyList(),
    val levelTitle: String = "Eco Beginner",
    val creditsToNextLevel: Int = 0,
    val isLoading: Boolean = true
)

class ProfileViewModel(private val repository: CarbonRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            repository.getProfile().collect { profile ->
                if (profile != null) {
                    _uiState.update {
                        it.copy(
                            profile = profile,
                            levelTitle = GamificationManager.getLevelTitle(profile.currentLevel),
                            creditsToNextLevel = GamificationManager.getCreditsForNextLevel(profile.carbonCredits),
                            isLoading = false
                        )
                    }
                } else {
                    _uiState.update { it.copy(isLoading = false) }
                }
            }
        }
        viewModelScope.launch {
            repository.getAllBadges().collect { badges ->
                _uiState.update { it.copy(badges = badges) }
            }
        }
    }
}
