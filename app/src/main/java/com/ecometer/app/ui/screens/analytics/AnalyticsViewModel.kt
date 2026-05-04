package com.ecometer.app.ui.screens.analytics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ecometer.app.data.local.entity.CarbonEntry
import com.ecometer.app.data.repository.CarbonRepository
import com.ecometer.app.domain.model.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

data class AnalyticsUiState(
    val entries: List<CarbonEntry> = emptyList(),
    val analyticsData: AnalyticsData = AnalyticsData(),
    val selectedPeriod: Int = 2, // 0=daily, 1=weekly, 2=monthly
    val isLoading: Boolean = true
)

class AnalyticsViewModel(private val repository: CarbonRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(AnalyticsUiState())
    val uiState: StateFlow<AnalyticsUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            repository.getAllEntries().collect { entries ->
                val analytics = buildAnalytics(entries)
                _uiState.value = AnalyticsUiState(
                    entries = entries,
                    analyticsData = analytics,
                    isLoading = false
                )
            }
        }
    }

    fun setPeriod(period: Int) {
        _uiState.update { it.copy(selectedPeriod = period) }
    }

    private fun buildAnalytics(entries: List<CarbonEntry>): AnalyticsData {
        if (entries.isEmpty()) return AnalyticsData()

        val dateFormat = SimpleDateFormat("dd MMM", Locale.getDefault())

        val scoreTrend = entries.takeLast(10).map { entry ->
            TrendPoint(
                label = dateFormat.format(Date(entry.timestamp)),
                value = entry.totalScore,
                timestamp = entry.timestamp
            )
        }

        val electricityTrend = entries.takeLast(10).map {
            TrendPoint(dateFormat.format(Date(it.timestamp)), it.electricityScore, it.timestamp)
        }

        val fuelTrend = entries.takeLast(10).map {
            TrendPoint(dateFormat.format(Date(it.timestamp)), it.fuelScore, it.timestamp)
        }

        val foodTrend = entries.takeLast(10).map {
            TrendPoint(dateFormat.format(Date(it.timestamp)), it.foodScore, it.timestamp)
        }

        val shoppingTrend = entries.takeLast(10).map {
            TrendPoint(dateFormat.format(Date(it.timestamp)), it.shoppingScore, it.timestamp)
        }

        val insights = buildInsights(entries)
        val avgScore = entries.map { it.totalScore }.average()
        val bestScore = entries.minOfOrNull { it.totalScore } ?: 0.0

        return AnalyticsData(
            scoreTrend = scoreTrend,
            electricityTrend = electricityTrend,
            fuelTrend = fuelTrend,
            foodTrend = foodTrend,
            shoppingTrend = shoppingTrend,
            insights = insights,
            averageScore = avgScore,
            bestScore = bestScore,
            totalEntries = entries.size
        )
    }

    private fun buildInsights(entries: List<CarbonEntry>): List<Insight> {
        val insights = mutableListOf<Insight>()
        if (entries.size < 2) {
            insights.add(Insight("Keep tracking!", "Add more entries to see your trends and progress.", InsightType.INFO))
            return insights
        }

        val latest = entries.first()
        val previous = entries[1]

        // Overall trend
        val change = ((latest.totalScore - previous.totalScore) / previous.totalScore * 100).toFloat()
        if (change < 0) {
            insights.add(Insight(
                "Carbon score improved!",
                "Your footprint dropped by ${String.format("%.1f", -change)}% compared to last entry.",
                InsightType.IMPROVEMENT,
                change
            ))
        } else if (change > 5) {
            insights.add(Insight(
                "Carbon score increased",
                "Your footprint rose by ${String.format("%.1f", change)}%. Check which categories need attention.",
                InsightType.WARNING,
                change
            ))
        }

        // Category insights
        val highestCategory = mapOf(
            "Electricity" to latest.electricityScore,
            "Water" to latest.waterScore,
            "Fuel" to latest.fuelScore,
            "Food" to latest.foodScore,
            "Shopping" to latest.shoppingScore
        ).maxByOrNull { it.value }

        highestCategory?.let {
            insights.add(Insight(
                "${it.key} is your biggest contributor",
                "${it.key} accounts for ${String.format("%.1f", it.value / latest.totalScore * 100)}% of your total carbon footprint.",
                InsightType.INFO
            ))
        }

        // Electricity comparison
        if (latest.electricityScore < previous.electricityScore) {
            val drop = ((previous.electricityScore - latest.electricityScore) / previous.electricityScore * 100).toFloat()
            insights.add(Insight(
                "Electricity usage improved",
                "Your electricity footprint dropped ${String.format("%.1f", drop)}% since last entry. Great job!",
                InsightType.ACHIEVEMENT,
                -drop
            ))
        }

        return insights
    }
}
