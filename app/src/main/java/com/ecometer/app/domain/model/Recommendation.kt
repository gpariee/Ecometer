package com.ecometer.app.domain.model

data class Recommendation(
    val id: String,
    val title: String,
    val description: String,
    val category: String, // electricity, water, fuel, food, shopping
    val timeframe: String, // short_term, medium_term, long_term
    val reason: String,
    val impactLevel: String, // high, medium, low
    val potentialSavingKgCO2: Double = 0.0,
    val potentialSavingRupees: Double = 0.0
)
