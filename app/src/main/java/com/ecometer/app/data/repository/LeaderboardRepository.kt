package com.ecometer.app.data.repository

import com.ecometer.app.domain.model.LeaderboardEntry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class LeaderboardRepository {

    // In production, this connects to Firebase Firestore.
    // For now, using mock data to show the leaderboard working.

    fun getLeaderboard(city: String = ""): Flow<List<LeaderboardEntry>> = flow {
        // Mock leaderboard data simulating Indian users
        val mockData = listOf(
            LeaderboardEntry(
                rank = 1,
                displayName = "GreenWarrior_Delhi",
                city = "Delhi",
                score = 142.5,
                improvementPercent = 28.5f,
                carbonCredits = 850,
                level = 12,
                badgeCount = 8
            ),
            LeaderboardEntry(
                rank = 2,
                displayName = "EcoChampion_Mum",
                city = "Mumbai",
                score = 158.3,
                improvementPercent = 24.2f,
                carbonCredits = 720,
                level = 10,
                badgeCount = 7
            ),
            LeaderboardEntry(
                rank = 3,
                displayName = "PlanetSaver_Blr",
                city = "Bangalore",
                score = 165.1,
                improvementPercent = 22.0f,
                carbonCredits = 680,
                level = 9,
                badgeCount = 6
            ),
            LeaderboardEntry(
                rank = 4,
                displayName = "CarbonCutter_Hyd",
                city = "Hyderabad",
                score = 178.9,
                improvementPercent = 19.5f,
                carbonCredits = 590,
                level = 8,
                badgeCount = 5
            ),
            LeaderboardEntry(
                rank = 5,
                displayName = "EcoFriendly_Che",
                city = "Chennai",
                score = 185.2,
                improvementPercent = 17.8f,
                carbonCredits = 520,
                level = 7,
                badgeCount = 5
            ),
            LeaderboardEntry(
                rank = 6,
                displayName = "GreenLiving_Pune",
                city = "Pune",
                score = 192.7,
                improvementPercent = 15.3f,
                carbonCredits = 460,
                level = 7,
                badgeCount = 4
            ),
            LeaderboardEntry(
                rank = 7,
                displayName = "NatureFirst_Kol",
                city = "Kolkata",
                score = 201.4,
                improvementPercent = 13.1f,
                carbonCredits = 400,
                level = 6,
                badgeCount = 4
            ),
            LeaderboardEntry(
                rank = 8,
                displayName = "SustainaLife_Jai",
                city = "Jaipur",
                score = 210.6,
                improvementPercent = 11.5f,
                carbonCredits = 350,
                level = 5,
                badgeCount = 3
            ),
            LeaderboardEntry(
                rank = 9,
                displayName = "CleanIndia_Lko",
                city = "Lucknow",
                score = 225.8,
                improvementPercent = 9.2f,
                carbonCredits = 280,
                level = 4,
                badgeCount = 3
            ),
            LeaderboardEntry(
                rank = 10,
                displayName = "EarthCare_Ahm",
                city = "Ahmedabad",
                score = 238.1,
                improvementPercent = 7.8f,
                carbonCredits = 220,
                level = 4,
                badgeCount = 2
            )
        )
        val filtered = if (city.isNotEmpty()) {
            mockData.filter { it.city.equals(city, ignoreCase = true) }
        } else mockData
        emit(filtered)
    }

    suspend fun submitScore(entry: LeaderboardEntry) {
        // In production: write to Firestore
        // firestore.collection("leaderboard").document(userId).set(entry)
    }
}
