package com.ecometer.app.domain

import com.ecometer.app.data.local.entity.Badge
import com.ecometer.app.data.local.entity.CarbonEntry
import com.ecometer.app.data.local.entity.UserProfile

/**
 * Manages gamification: badges, streaks, levels, and carbon credit points.
 */
object GamificationManager {

    // Points system
    private const val POINTS_PER_ENTRY = 10
    private const val POINTS_STREAK_BONUS = 5
    private const val POINTS_TARGET_HIT = 50
    private const val POINTS_IMPROVEMENT = 25
    private const val POINTS_PER_LEVEL = 100

    fun getDefaultBadges(): List<Badge> = listOf(
        Badge(
            id = "first_calc",
            name = "First Calculation",
            description = "Completed your first carbon footprint calculation",
            iconName = "eco",
            category = "general"
        ),
        Badge(
            id = "weekly_improver",
            name = "Weekly Improver",
            description = "Reduced your carbon score for a full week",
            iconName = "trending_down",
            category = "reduction"
        ),
        Badge(
            id = "low_carbon",
            name = "Low Carbon Achiever",
            description = "Achieved a carbon score below 200 kg CO₂",
            iconName = "stars",
            category = "reduction"
        ),
        Badge(
            id = "community_leader",
            name = "Community Leader",
            description = "Ranked in top 10 on the leaderboard",
            iconName = "military_tech",
            category = "community"
        ),
        Badge(
            id = "streak_3",
            name = "3-Day Streak",
            description = "Tracked your footprint for 3 consecutive days",
            iconName = "local_fire_department",
            category = "streak"
        ),
        Badge(
            id = "streak_7",
            name = "Week Warrior",
            description = "Tracked your footprint for 7 consecutive days",
            iconName = "whatshot",
            category = "streak"
        ),
        Badge(
            id = "streak_30",
            name = "Streak Master",
            description = "Tracked your footprint for 30 consecutive days",
            iconName = "bolt",
            category = "streak"
        ),
        Badge(
            id = "green_home",
            name = "Green Home",
            description = "Achieved excellent scores in all categories",
            iconName = "home",
            category = "reduction"
        ),
        Badge(
            id = "five_entries",
            name = "Consistent Tracker",
            description = "Completed 5 carbon footprint calculations",
            iconName = "format_list_numbered",
            category = "general"
        ),
        Badge(
            id = "target_achieved",
            name = "Target Achiever",
            description = "Hit your monthly carbon reduction target",
            iconName = "flag",
            category = "reduction"
        )
    )

    fun calculateCreditsForEntry(
        entry: CarbonEntry,
        previousEntry: CarbonEntry?,
        profile: UserProfile
    ): Int {
        var credits = POINTS_PER_ENTRY

        // Streak bonus
        if (profile.streakDays > 0) {
            credits += POINTS_STREAK_BONUS * (profile.streakDays / 3).coerceAtMost(5)
        }

        // Improvement bonus
        if (previousEntry != null && entry.totalScore < previousEntry.totalScore) {
            credits += POINTS_IMPROVEMENT
        }

        return credits
    }

    fun checkBadgeUnlocks(
        entry: CarbonEntry,
        profile: UserProfile,
        entryCount: Int
    ): List<String> {
        val unlocked = mutableListOf<String>()

        // First calculation
        if (entryCount == 1) unlocked.add("first_calc")

        // Low carbon achiever
        if (entry.totalScore < 200) unlocked.add("low_carbon")

        // 5 entries
        if (entryCount >= 5) unlocked.add("five_entries")

        // Streak badges
        if (profile.streakDays >= 3) unlocked.add("streak_3")
        if (profile.streakDays >= 7) unlocked.add("streak_7")
        if (profile.streakDays >= 30) unlocked.add("streak_30")

        // Green home — all categories below threshold
        if (entry.electricityScore < 50 &&
            entry.waterScore < 3 &&
            entry.fuelScore < 30 &&
            entry.foodScore < 40 &&
            entry.shoppingScore < 10
        ) {
            unlocked.add("green_home")
        }

        return unlocked
    }

    fun calculateLevel(totalCredits: Int): Int {
        return (totalCredits / POINTS_PER_LEVEL) + 1
    }

    fun getCreditsForNextLevel(currentCredits: Int): Int {
        val currentLevel = calculateLevel(currentCredits)
        return (currentLevel * POINTS_PER_LEVEL) - currentCredits
    }

    fun getLevelTitle(level: Int): String {
        return when {
            level >= 20 -> "Eco Legend"
            level >= 15 -> "Carbon Champion"
            level >= 10 -> "Green Guardian"
            level >= 7 -> "Earth Protector"
            level >= 5 -> "Eco Warrior"
            level >= 3 -> "Green Starter"
            else -> "Eco Beginner"
        }
    }

    fun updateStreak(profile: UserProfile): Int {
        val now = System.currentTimeMillis()
        val oneDayMs = 24 * 60 * 60 * 1000L
        val daysSinceLastEntry = (now - profile.lastEntryDate) / oneDayMs

        return when {
            daysSinceLastEntry <= 1 -> profile.streakDays + 1
            daysSinceLastEntry <= 2 -> profile.streakDays // Grace period
            else -> 1 // Reset streak
        }
    }
}
