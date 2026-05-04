package com.ecometer.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey val id: String = "current_user",
    val name: String = "",
    val email: String = "",
    val mobile: String = "",
    val city: String = "",
    val state: String = "",
    val carbonCredits: Int = 0,
    val currentLevel: Int = 1,
    val streakDays: Int = 0,
    val lastEntryDate: Long = 0,
    val totalEntries: Int = 0,
    val displayName: String = "",
    val joinedTimestamp: Long = System.currentTimeMillis()
)
