package com.ecometer.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "carbon_entries")
data class CarbonEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestamp: Long = System.currentTimeMillis(),

    // Electricity
    val electricityBillRupees: Double = 0.0,
    val electricityUnitsKwh: Double = 0.0,

    // Water
    val waterBillRupees: Double = 0.0,
    val waterUsageLitresPerDay: Double = 0.0,

    // Fuel
    val petrolLitres: Double = 0.0,
    val dieselLitres: Double = 0.0,
    val cngKg: Double = 0.0,
    val evChargingKwh: Double = 0.0,

    // Food
    val foodType: String = "vegetarian", // vegetarian, non_vegetarian, vegan, eggetarian
    val foodWasteKg: Double = 0.0,

    // Shopping
    val shoppingSpendRupees: Double = 0.0,
    val onlineOrdersCount: Int = 0,

    // Optional
    val householdMembers: Int = 1,
    val city: String = "",
    val state: String = "",

    // Calculated scores (kg CO2 per month)
    val electricityScore: Double = 0.0,
    val waterScore: Double = 0.0,
    val fuelScore: Double = 0.0,
    val foodScore: Double = 0.0,
    val shoppingScore: Double = 0.0,
    val totalScore: Double = 0.0
)
