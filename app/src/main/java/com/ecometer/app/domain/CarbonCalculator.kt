package com.ecometer.app.domain

import com.ecometer.app.data.local.entity.CarbonEntry

/**
 * Carbon footprint calculator with Indian emission factors.
 *
 * Emission factors based on:
 * - India's grid emission factor: ~0.82 kg CO2/kWh (CEA, 2023)
 * - Average electricity tariff: ~₹7-8/kWh
 * - Petrol: 2.31 kg CO2/litre
 * - Diesel: 2.68 kg CO2/litre
 * - CNG: 2.75 kg CO2/kg
 * - Water treatment: ~0.3 kg CO2 per 1000 litres
 * - Food: varies by diet type
 * - Shopping: ~0.5 kg CO2 per ₹100 spent (estimated lifecycle)
 */
object CarbonCalculator {

    // Emission factors
    private const val ELECTRICITY_KG_CO2_PER_KWH = 0.82
    private const val ELECTRICITY_RATE_PER_UNIT = 7.5 // Average ₹ per kWh in India
    private const val WATER_KG_CO2_PER_1000L = 0.3
    private const val WATER_RATE_PER_KL = 30.0 // Average ₹ per 1000 litres
    private const val PETROL_KG_CO2_PER_LITRE = 2.31
    private const val DIESEL_KG_CO2_PER_LITRE = 2.68
    private const val CNG_KG_CO2_PER_KG = 2.75
    private const val EV_KG_CO2_PER_KWH = 0.82 // Same as grid
    private const val FOOD_WASTE_KG_CO2_PER_KG = 2.5
    private const val SHOPPING_KG_CO2_PER_100_RUPEES = 0.5
    private const val ONLINE_ORDER_KG_CO2_PER_ORDER = 1.2 // Packaging + delivery

    // Food type monthly emission factors (kg CO2 per person per month)
    private val FOOD_TYPE_EMISSIONS = mapOf(
        "vegetarian" to 40.0,
        "eggetarian" to 48.0,
        "non_vegetarian" to 65.0,
        "vegan" to 32.0
    )

    fun calculateElectricityScore(billRupees: Double, unitsKwh: Double): Double {
        return if (unitsKwh > 0) {
            unitsKwh * ELECTRICITY_KG_CO2_PER_KWH
        } else if (billRupees > 0) {
            val estimatedUnits = billRupees / ELECTRICITY_RATE_PER_UNIT
            estimatedUnits * ELECTRICITY_KG_CO2_PER_KWH
        } else 0.0
    }

    fun calculateWaterScore(billRupees: Double, usageLitresPerDay: Double): Double {
        return if (usageLitresPerDay > 0) {
            (usageLitresPerDay * 30) / 1000.0 * WATER_KG_CO2_PER_1000L
        } else if (billRupees > 0) {
            val estimatedKL = billRupees / WATER_RATE_PER_KL
            estimatedKL * WATER_KG_CO2_PER_1000L
        } else 0.0
    }

    fun calculateFuelScore(
        petrolLitres: Double,
        dieselLitres: Double,
        cngKg: Double,
        evChargingKwh: Double
    ): Double {
        return (petrolLitres * PETROL_KG_CO2_PER_LITRE) +
                (dieselLitres * DIESEL_KG_CO2_PER_LITRE) +
                (cngKg * CNG_KG_CO2_PER_KG) +
                (evChargingKwh * EV_KG_CO2_PER_KWH)
    }

    fun calculateFoodScore(foodType: String, foodWasteKg: Double, members: Int): Double {
        val baseEmission = FOOD_TYPE_EMISSIONS[foodType] ?: 40.0
        val wasteEmission = foodWasteKg * FOOD_WASTE_KG_CO2_PER_KG
        return (baseEmission * members) + wasteEmission
    }

    fun calculateShoppingScore(spendRupees: Double, onlineOrders: Int): Double {
        val spendEmission = (spendRupees / 100.0) * SHOPPING_KG_CO2_PER_100_RUPEES
        val orderEmission = onlineOrders * ONLINE_ORDER_KG_CO2_PER_ORDER
        return spendEmission + orderEmission
    }

    fun calculateTotalScore(entry: CarbonEntry): CarbonEntry {
        val electricityScore = calculateElectricityScore(entry.electricityBillRupees, entry.electricityUnitsKwh)
        val waterScore = calculateWaterScore(entry.waterBillRupees, entry.waterUsageLitresPerDay)
        val fuelScore = calculateFuelScore(entry.petrolLitres, entry.dieselLitres, entry.cngKg, entry.evChargingKwh)
        val foodScore = calculateFoodScore(entry.foodType, entry.foodWasteKg, entry.householdMembers)
        val shoppingScore = calculateShoppingScore(entry.shoppingSpendRupees, entry.onlineOrdersCount)
        val totalScore = electricityScore + waterScore + fuelScore + foodScore + shoppingScore

        return entry.copy(
            electricityScore = Math.round(electricityScore * 100.0) / 100.0,
            waterScore = Math.round(waterScore * 100.0) / 100.0,
            fuelScore = Math.round(fuelScore * 100.0) / 100.0,
            foodScore = Math.round(foodScore * 100.0) / 100.0,
            shoppingScore = Math.round(shoppingScore * 100.0) / 100.0,
            totalScore = Math.round(totalScore * 100.0) / 100.0
        )
    }

    fun getScoreRating(score: Double): String {
        return when {
            score < 150 -> "Excellent"
            score < 250 -> "Good"
            score < 400 -> "Average"
            score < 600 -> "Poor"
            else -> "Needs Improvement"
        }
    }

    fun getCategoryPercentages(entry: CarbonEntry): Map<String, Float> {
        if (entry.totalScore == 0.0) return emptyMap()
        return mapOf(
            "Electricity" to (entry.electricityScore / entry.totalScore * 100).toFloat(),
            "Water" to (entry.waterScore / entry.totalScore * 100).toFloat(),
            "Fuel" to (entry.fuelScore / entry.totalScore * 100).toFloat(),
            "Food" to (entry.foodScore / entry.totalScore * 100).toFloat(),
            "Shopping" to (entry.shoppingScore / entry.totalScore * 100).toFloat()
        )
    }

    fun getHighestCategory(entry: CarbonEntry): String {
        val scores = mapOf(
            "electricity" to entry.electricityScore,
            "water" to entry.waterScore,
            "fuel" to entry.fuelScore,
            "food" to entry.foodScore,
            "shopping" to entry.shoppingScore
        )
        return scores.maxByOrNull { it.value }?.key ?: "electricity"
    }
}
