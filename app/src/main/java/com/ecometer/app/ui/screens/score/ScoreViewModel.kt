package com.ecometer.app.ui.screens.score

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ecometer.app.data.local.entity.CarbonEntry
import com.ecometer.app.data.local.entity.CarbonTarget
import com.ecometer.app.data.repository.CarbonRepository
import com.ecometer.app.domain.CarbonCalculator
import com.ecometer.app.domain.TargetGenerator
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class ScoreUiState(
    val entry: CarbonEntry? = null,
    val target: CarbonTarget? = null,
    val categoryPercentages: Map<String, Float> = emptyMap(),
    val scoreRating: String = "",
    val weeklyMilestones: List<Pair<Int, Double>> = emptyList(),
    val isLoading: Boolean = true
)

class ScoreViewModel(
    private val entryId: Long,
    private val repository: CarbonRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(ScoreUiState())
    val uiState: StateFlow<ScoreUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            val entry = repository.getEntryById(entryId)
            if (entry != null) {
                val percentages = CarbonCalculator.getCategoryPercentages(entry)
                val rating = CarbonCalculator.getScoreRating(entry.totalScore)

                repository.getActiveTarget().collect { target ->
                    val milestones = target?.let { TargetGenerator.getWeeklyMilestones(it) } ?: emptyList()
                    _uiState.value = ScoreUiState(
                        entry = entry,
                        target = target,
                        categoryPercentages = percentages,
                        scoreRating = rating,
                        weeklyMilestones = milestones,
                        isLoading = false
                    )
                }
            }
        }
    }
}
