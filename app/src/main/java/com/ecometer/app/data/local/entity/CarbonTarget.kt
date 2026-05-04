package com.ecometer.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "carbon_targets")
data class CarbonTarget(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val targetScore: Double = 0.0,
    val currentScore: Double = 0.0,
    val weeklyGoal: Double = 0.0,
    val monthlyGoal: Double = 0.0,
    val electricityTarget: Double = 0.0,
    val waterTarget: Double = 0.0,
    val fuelTarget: Double = 0.0,
    val foodTarget: Double = 0.0,
    val shoppingTarget: Double = 0.0,
    val startDate: Long = System.currentTimeMillis(),
    val endDate: Long = 0,
    val isActive: Boolean = true,
    val progressPercent: Float = 0f
)
