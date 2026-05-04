package com.ecometer.app.ui.screens.recommendations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ecometer.app.data.local.entity.CarbonEntry
import com.ecometer.app.data.repository.CarbonRepository
import com.ecometer.app.domain.RecommendationEngine
import com.ecometer.app.domain.model.Recommendation
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class RecommendationUiState(
    val entry: CarbonEntry? = null,
    val recommendations: List<Recommendation> = emptyList(),
    val isLoading: Boolean = true
)

class RecommendationViewModel(
    private val entryId: Long,
    private val repository: CarbonRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(RecommendationUiState())
    val uiState: StateFlow<RecommendationUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            val entry = repository.getEntryById(entryId)
            if (entry != null) {
                val recs = RecommendationEngine.getRecommendations(entry)
                _uiState.value = RecommendationUiState(
                    entry = entry,
                    recommendations = recs,
                    isLoading = false
                )
            }
        }
    }
}
