package com.ecometer.app.domain

import com.ecometer.app.data.local.entity.CarbonEntry
import com.ecometer.app.data.local.entity.CarbonTarget

/**
 * Generates realistic carbon reduction targets based on current usage patterns.
 * Targets aim for 10-20% reduction over a month, broken into weekly milestones.
 */
object TargetGenerator {

    private const val TARGET_REDUCTION_PERCENT = 0.15 // 15% reduction target
    private const val WEEKLY_STEPS = 4

    fun generateTarget(currentEntry: CarbonEntry): CarbonTarget {
        val targetScore = currentEntry.totalScore * (1 - TARGET_REDUCTION_PERCENT)
        val monthlyReduction = currentEntry.totalScore - targetScore
        val weeklyGoal = monthlyReduction / WEEKLY_STEPS

        return CarbonTarget(
            currentScore = currentEntry.totalScore,
            targetScore = Math.round(targetScore * 100.0) / 100.0,
            weeklyGoal = Math.round(weeklyGoal * 100.0) / 100.0,
            monthlyGoal = Math.round(monthlyReduction * 100.0) / 100.0,
            electricityTarget = currentEntry.electricityScore * (1 - getReductionForCategory("electricity", currentEntry)),
            waterTarget = currentEntry.waterScore * (1 - getReductionForCategory("water", currentEntry)),
            fuelTarget = currentEntry.fuelScore * (1 - getReductionForCategory("fuel", currentEntry)),
            foodTarget = currentEntry.foodScore * (1 - getReductionForCategory("food", currentEntry)),
            shoppingTarget = currentEntry.shoppingScore * (1 - getReductionForCategory("shopping", currentEntry)),
            startDate = System.currentTimeMillis(),
            endDate = System.currentTimeMillis() + (30L * 24 * 60 * 60 * 1000), // 30 days
            isActive = true
        )
    }

    /**
     * Higher reduction targets for categories with higher contribution.
     */
    private fun getReductionForCategory(category: String, entry: CarbonEntry): Double {
        val percentages = CarbonCalculator.getCategoryPercentages(entry)
        val categoryPercent = when (category) {
            "electricity" -> percentages["Electricity"] ?: 20f
            "water" -> percentages["Water"] ?: 20f
            "fuel" -> percentages["Fuel"] ?: 20f
            "food" -> percentages["Food"] ?: 20f
            "shopping" -> percentages["Shopping"] ?: 20f
            else -> 20f
        }

        // Higher contributors get steeper reduction targets
        return when {
            categoryPercent > 35 -> 0.20
            categoryPercent > 25 -> 0.15
            categoryPercent > 15 -> 0.10
            else -> 0.05
        }
    }

    fun calculateProgress(currentScore: Double, target: CarbonTarget): Float {
        if (target.currentScore <= target.targetScore) return 100f
        val totalReduction = target.currentScore - target.targetScore
        val achieved = target.currentScore - currentScore
        return ((achieved / totalReduction) * 100).toFloat().coerceIn(0f, 100f)
    }

    fun getWeeklyMilestones(target: CarbonTarget): List<Pair<Int, Double>> {
        val reduction = target.currentScore - target.targetScore
        return (1..4).map { week ->
            week to (target.currentScore - (reduction / 4 * week))
        }
    }
}
