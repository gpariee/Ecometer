package com.ecometer.app.domain.model

data class AnalyticsData(
    val period: String = "monthly",
    val scoreTrend: List<TrendPoint> = emptyList(),
    val electricityTrend: List<TrendPoint> = emptyList(),
    val fuelTrend: List<TrendPoint> = emptyList(),
    val foodTrend: List<TrendPoint> = emptyList(),
    val shoppingTrend: List<TrendPoint> = emptyList(),
    val insights: List<Insight> = emptyList(),
    val averageScore: Double = 0.0,
    val bestScore: Double = 0.0,
    val totalEntries: Int = 0
)

data class TrendPoint(
    val label: String, // date label
    val value: Double,
    val timestamp: Long = 0
)

data class Insight(
    val title: String,
    val description: String,
    val type: InsightType = InsightType.INFO,
    val changePercent: Float = 0f
)

enum class InsightType {
    IMPROVEMENT, WARNING, INFO, ACHIEVEMENT
}
