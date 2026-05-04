package com.ecometer.app.ui.screens.input

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ecometer.app.data.local.entity.CarbonEntry
import com.ecometer.app.data.repository.CarbonRepository
import com.ecometer.app.domain.CarbonCalculator
import com.ecometer.app.domain.GamificationManager
import com.ecometer.app.domain.TargetGenerator
import kotlinx.coroutines.launch

data class InputUiState(
    // Electricity
    val electricityBill: String = "",
    val electricityUnits: String = "",
    // Water
    val waterBill: String = "",
    val waterUsage: String = "",
    // Fuel
    val petrolLitres: String = "",
    val dieselLitres: String = "",
    val cngKg: String = "",
    val evCharging: String = "",
    // Food
    val foodType: String = "vegetarian",
    val foodWaste: String = "",
    // Shopping
    val shoppingSpend: String = "",
    val onlineOrders: String = "",
    // Optional
    val householdMembers: String = "1",
    val city: String = "",
    val state: String = "",
    // UI state
    val isLoading: Boolean = false,
    val savedEntryId: Long? = null,
    val currentStep: Int = 0 // 0=electricity, 1=water, 2=fuel, 3=food, 4=shopping, 5=optional
)

class InputViewModel(private val repository: CarbonRepository) : ViewModel() {
    var uiState by mutableStateOf(InputUiState())
        private set

    fun updateField(field: String, value: String) {
        uiState = when (field) {
            "electricityBill" -> uiState.copy(electricityBill = value)
            "electricityUnits" -> uiState.copy(electricityUnits = value)
            "waterBill" -> uiState.copy(waterBill = value)
            "waterUsage" -> uiState.copy(waterUsage = value)
            "petrolLitres" -> uiState.copy(petrolLitres = value)
            "dieselLitres" -> uiState.copy(dieselLitres = value)
            "cngKg" -> uiState.copy(cngKg = value)
            "evCharging" -> uiState.copy(evCharging = value)
            "foodType" -> uiState.copy(foodType = value)
            "foodWaste" -> uiState.copy(foodWaste = value)
            "shoppingSpend" -> uiState.copy(shoppingSpend = value)
            "onlineOrders" -> uiState.copy(onlineOrders = value)
            "householdMembers" -> uiState.copy(householdMembers = value)
            "city" -> uiState.copy(city = value)
            "state" -> uiState.copy(state = value)
            else -> uiState
        }
    }

    fun setStep(step: Int) {
        uiState = uiState.copy(currentStep = step)
    }

    fun nextStep() {
        if (uiState.currentStep < 5) {
            uiState = uiState.copy(currentStep = uiState.currentStep + 1)
        }
    }

    fun previousStep() {
        if (uiState.currentStep > 0) {
            uiState = uiState.copy(currentStep = uiState.currentStep - 1)
        }
    }

    fun calculateAndSave() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)

            val entry = CarbonEntry(
                electricityBillRupees = uiState.electricityBill.toDoubleOrNull() ?: 0.0,
                electricityUnitsKwh = uiState.electricityUnits.toDoubleOrNull() ?: 0.0,
                waterBillRupees = uiState.waterBill.toDoubleOrNull() ?: 0.0,
                waterUsageLitresPerDay = uiState.waterUsage.toDoubleOrNull() ?: 0.0,
                petrolLitres = uiState.petrolLitres.toDoubleOrNull() ?: 0.0,
                dieselLitres = uiState.dieselLitres.toDoubleOrNull() ?: 0.0,
                cngKg = uiState.cngKg.toDoubleOrNull() ?: 0.0,
                evChargingKwh = uiState.evCharging.toDoubleOrNull() ?: 0.0,
                foodType = uiState.foodType,
                foodWasteKg = uiState.foodWaste.toDoubleOrNull() ?: 0.0,
                shoppingSpendRupees = uiState.shoppingSpend.toDoubleOrNull() ?: 0.0,
                onlineOrdersCount = uiState.onlineOrders.toIntOrNull() ?: 0,
                householdMembers = uiState.householdMembers.toIntOrNull() ?: 1,
                city = uiState.city,
                state = uiState.state
            )

            val calculatedEntry = CarbonCalculator.calculateTotalScore(entry)
            val entryId = repository.insertEntry(calculatedEntry)

            // Generate target
            val target = TargetGenerator.generateTarget(calculatedEntry)
            repository.insertTarget(target)

            // Update profile gamification
            val profile = repository.getProfileSync()
            val previousEntry = repository.getLatestEntry()
            if (profile != null) {
                val newStreak = GamificationManager.updateStreak(profile)
                val credits = GamificationManager.calculateCreditsForEntry(
                    calculatedEntry, previousEntry, profile
                )
                val entryCount = repository.getEntryCount()
                val newCredits = profile.carbonCredits + credits
                val newLevel = GamificationManager.calculateLevel(newCredits)

                repository.updateProfile(
                    profile.copy(
                        carbonCredits = newCredits,
                        currentLevel = newLevel,
                        streakDays = newStreak
                    )
                )
                repository.incrementEntries()

                // Check badge unlocks
                val unlockedBadges = GamificationManager.checkBadgeUnlocks(
                    calculatedEntry, profile, entryCount
                )
                unlockedBadges.forEach { badgeId ->
                    repository.unlockBadge(badgeId)
                }
            }

            uiState = uiState.copy(isLoading = false, savedEntryId = entryId)
        }
    }
}
