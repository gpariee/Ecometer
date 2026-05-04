package com.ecometer.app.domain.model

data class LeaderboardEntry(
    val rank: Int = 0,
    val displayName: String = "",
    val city: String = "",
    val score: Double = 0.0,
    val improvementPercent: Float = 0f,
    val carbonCredits: Int = 0,
    val level: Int = 1,
    val badgeCount: Int = 0
)
