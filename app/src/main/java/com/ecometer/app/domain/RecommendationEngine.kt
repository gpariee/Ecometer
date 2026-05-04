package com.ecometer.app.domain

import com.ecometer.app.data.local.entity.CarbonEntry
import com.ecometer.app.domain.model.Recommendation

/**
 * Rule-based AI recommendation engine for Indian households.
 * Structured for easy replacement with Gemini/OpenAI API calls later.
 *
 * To integrate a real AI service:
 * 1. Create an interface `RecommendationService`
 * 2. Implement this class as `LocalRecommendationEngine`
 * 3. Create `AIRecommendationEngine` that calls Gemini/OpenAI
 * 4. Swap the implementation in ViewModels
 */
object RecommendationEngine {

    fun getRecommendations(entry: CarbonEntry): List<Recommendation> {
        val recommendations = mutableListOf<Recommendation>()
        val highestCategory = CarbonCalculator.getHighestCategory(entry)

        // Always add category-specific recommendations for the highest contributor
        recommendations.addAll(getElectricityRecommendations(entry))
        recommendations.addAll(getWaterRecommendations(entry))
        recommendations.addAll(getFuelRecommendations(entry))
        recommendations.addAll(getFoodRecommendations(entry))
        recommendations.addAll(getShoppingRecommendations(entry))

        // Sort: highest impact category first, then by impact level
        val impactOrder = mapOf("high" to 0, "medium" to 1, "low" to 2)
        return recommendations.sortedWith(
            compareBy<Recommendation> {
                if (it.category == highestCategory) 0 else 1
            }.thenBy {
                impactOrder[it.impactLevel] ?: 2
            }
        )
    }

    private fun getElectricityRecommendations(entry: CarbonEntry): List<Recommendation> {
        val recs = mutableListOf<Recommendation>()

        if (entry.electricityScore > 80) {
            recs.add(
                Recommendation(
                    id = "elec_led",
                    title = "Switch to LED Bulbs & Appliances",
                    description = "Replace all CFL/incandescent bulbs with LED. LED bulbs use 75% less energy and last 25 times longer. Check for BEE 5-star rated appliances.",
                    category = "electricity",
                    timeframe = "short_term",
                    reason = "Your electricity footprint is ${String.format("%.1f", entry.electricityScore)} kg CO₂/month. LED bulbs can cut lighting energy by up to 75%, which for Indian households typically means ₹300-500 monthly savings.",
                    impactLevel = "high",
                    potentialSavingKgCO2 = entry.electricityScore * 0.15,
                    potentialSavingRupees = entry.electricityBillRupees * 0.15
                )
            )
            recs.add(
                Recommendation(
                    id = "elec_peak",
                    title = "Reduce Peak Hour Usage",
                    description = "Avoid using heavy appliances (AC, geyser, iron) during peak hours (6-10 PM). Run washing machine and dishwasher during off-peak hours.",
                    category = "electricity",
                    timeframe = "short_term",
                    reason = "Peak hour electricity often comes from less efficient power plants. Shifting usage can reduce both your carbon footprint and bill under time-of-day tariff plans.",
                    impactLevel = "medium",
                    potentialSavingKgCO2 = entry.electricityScore * 0.08,
                    potentialSavingRupees = entry.electricityBillRupees * 0.08
                )
            )
        }

        if (entry.electricityScore > 120) {
            recs.add(
                Recommendation(
                    id = "elec_solar",
                    title = "Consider Rooftop Solar Panels",
                    description = "Install a rooftop solar system under PM Surya Ghar Yojana. Government subsidies cover up to 40% of cost for systems up to 3kW. ROI in 4-5 years.",
                    category = "electricity",
                    timeframe = "long_term",
                    reason = "Your high electricity consumption (${String.format("%.0f", entry.electricityUnitsKwh)} kWh) makes solar a strong investment. India gets 300+ sunny days — solar can eliminate 60-80% of your grid dependency.",
                    impactLevel = "high",
                    potentialSavingKgCO2 = entry.electricityScore * 0.60,
                    potentialSavingRupees = entry.electricityBillRupees * 0.60
                )
            )
        }

        if (entry.electricityScore > 50) {
            recs.add(
                Recommendation(
                    id = "elec_ac",
                    title = "Optimize AC Usage",
                    description = "Set AC to 24°C (BEE recommendation). Each degree lower increases energy use by 6%. Use a timer and clean filters monthly.",
                    category = "electricity",
                    timeframe = "short_term",
                    reason = "Air conditioning accounts for 40-60% of household electricity in Indian summers. Setting AC to 24°C instead of 20°C can save up to 24% cooling energy.",
                    impactLevel = "high",
                    potentialSavingKgCO2 = entry.electricityScore * 0.12,
                    potentialSavingRupees = entry.electricityBillRupees * 0.12
                )
            )
        }

        return recs
    }

    private fun getWaterRecommendations(entry: CarbonEntry): List<Recommendation> {
        val recs = mutableListOf<Recommendation>()

        if (entry.waterScore > 1) {
            recs.add(
                Recommendation(
                    id = "water_leak",
                    title = "Fix Water Leaks Immediately",
                    description = "A dripping tap wastes 15-20 litres/day. Check all taps, pipes, and toilet flush tanks for leaks. Fix them to save water and reduce your carbon footprint.",
                    category = "water",
                    timeframe = "short_term",
                    reason = "Treating and pumping water requires significant energy. Even small leaks add up — a single dripping tap wastes over 5,000 litres per year.",
                    impactLevel = "medium",
                    potentialSavingKgCO2 = entry.waterScore * 0.15,
                    potentialSavingRupees = entry.waterBillRupees * 0.10
                )
            )
            recs.add(
                Recommendation(
                    id = "water_harvest",
                    title = "Install Rainwater Harvesting",
                    description = "Set up a rooftop rainwater harvesting system. Many Indian states offer property tax rebates for RWH installation. Recharge groundwater and reduce dependency on municipal supply.",
                    category = "water",
                    timeframe = "long_term",
                    reason = "India faces severe water stress. Harvesting rainwater from even a small roof (100 sq ft) can capture 50,000+ litres annually — reducing pumping energy and your water footprint.",
                    impactLevel = "high",
                    potentialSavingKgCO2 = entry.waterScore * 0.30,
                    potentialSavingRupees = entry.waterBillRupees * 0.25
                )
            )
        }

        if (entry.waterUsageLitresPerDay > 150) {
            recs.add(
                Recommendation(
                    id = "water_efficient",
                    title = "Use Water-Efficient Fixtures",
                    description = "Install low-flow showerheads and aerators on taps. Use bucket instead of shower for daily baths — saves 50-80 litres per bath.",
                    category = "water",
                    timeframe = "medium_term",
                    reason = "Your daily water usage (${String.format("%.0f", entry.waterUsageLitresPerDay)} litres) is above average. Low-flow fixtures can reduce consumption by 30-40% without affecting comfort.",
                    impactLevel = "medium",
                    potentialSavingKgCO2 = entry.waterScore * 0.20,
                    potentialSavingRupees = entry.waterBillRupees * 0.20
                )
            )
        }

        return recs
    }

    private fun getFuelRecommendations(entry: CarbonEntry): List<Recommendation> {
        val recs = mutableListOf<Recommendation>()

        if (entry.fuelScore > 30) {
            recs.add(
                Recommendation(
                    id = "fuel_public",
                    title = "Use Public Transport or Carpool",
                    description = "Use Metro, bus, or local train for daily commute. Carpool with colleagues. Even 2-3 days a week of public transport makes a big difference.",
                    category = "fuel",
                    timeframe = "short_term",
                    reason = "Your fuel consumption contributes ${String.format("%.1f", entry.fuelScore)} kg CO₂/month. Indian metros and buses are steadily becoming cleaner. Carpooling cuts per-person emissions by 50-75%.",
                    impactLevel = "high",
                    potentialSavingKgCO2 = entry.fuelScore * 0.30,
                    potentialSavingRupees = (entry.petrolLitres * 100 + entry.dieselLitres * 90) * 0.30
                )
            )
        }

        if (entry.petrolLitres > 20) {
            recs.add(
                Recommendation(
                    id = "fuel_ev",
                    title = "Consider Switching to EV",
                    description = "Electric two-wheelers and cars have become affordable in India. With government subsidies under FAME-II, EVs are now cost-competitive. Running cost is ₹1-1.5/km vs ₹5-7/km for petrol.",
                    category = "fuel",
                    timeframe = "long_term",
                    reason = "At ${String.format("%.0f", entry.petrolLitres)} litres/month petrol usage, switching to EV could save over ₹5,000/month in fuel costs while reducing emissions by 40-60%.",
                    impactLevel = "high",
                    potentialSavingKgCO2 = entry.fuelScore * 0.50,
                    potentialSavingRupees = entry.petrolLitres * 100 * 0.60
                )
            )
        }

        if (entry.fuelScore > 15) {
            recs.add(
                Recommendation(
                    id = "fuel_maintain",
                    title = "Maintain Vehicle Properly",
                    description = "Regular servicing, proper tyre pressure, and smooth driving habits can improve mileage by 10-15%. Avoid sudden acceleration and idling.",
                    category = "fuel",
                    timeframe = "short_term",
                    reason = "Under-inflated tyres alone can reduce mileage by 3%. Combined with regular servicing and eco-driving habits, you can save significantly on fuel without changing your travel pattern.",
                    impactLevel = "medium",
                    potentialSavingKgCO2 = entry.fuelScore * 0.12,
                    potentialSavingRupees = (entry.petrolLitres * 100 + entry.dieselLitres * 90) * 0.12
                )
            )
        }

        return recs
    }

    private fun getFoodRecommendations(entry: CarbonEntry): List<Recommendation> {
        val recs = mutableListOf<Recommendation>()

        if (entry.foodType == "non_vegetarian") {
            recs.add(
                Recommendation(
                    id = "food_meatless",
                    title = "Try Meatless Mondays",
                    description = "Start with one vegetarian day per week. Indian cuisine has incredible vegetarian options — dal, paneer, rajma, chole, idli, dosa. Gradually increase to 2-3 days.",
                    category = "food",
                    timeframe = "short_term",
                    reason = "Non-vegetarian diets produce 60-70% more emissions than vegetarian diets. Even reducing meat consumption by 1 day/week can cut your food carbon footprint by 15%.",
                    impactLevel = "high",
                    potentialSavingKgCO2 = entry.foodScore * 0.15
                )
            )
        }

        if (entry.foodWasteKg > 2) {
            recs.add(
                Recommendation(
                    id = "food_waste",
                    title = "Reduce Food Wastage",
                    description = "Plan meals weekly, buy only what you need, store food properly. Compost kitchen waste. India wastes 68.7 million tonnes of food annually — even small household efforts help.",
                    category = "food",
                    timeframe = "short_term",
                    reason = "Your food waste (${String.format("%.1f", entry.foodWasteKg)} kg/month) generates ${String.format("%.1f", entry.foodWasteKg * 2.5)} kg CO₂ through decomposition. Planning meals and proper storage can cut waste by 50%.",
                    impactLevel = "high",
                    potentialSavingKgCO2 = entry.foodWasteKg * 2.5 * 0.50
                )
            )
        }

        recs.add(
            Recommendation(
                id = "food_local",
                title = "Buy Local & Seasonal Produce",
                description = "Purchase from local sabzi mandi or farmers' markets. Seasonal fruits and vegetables have lower transport emissions and are fresher and cheaper.",
                category = "food",
                timeframe = "medium_term",
                reason = "Imported and out-of-season food travels thousands of kilometres, adding 2-5x more transport emissions. Local markets in India offer fresh produce with minimal carbon footprint.",
                impactLevel = "medium",
                potentialSavingKgCO2 = entry.foodScore * 0.08
            )
        )

        return recs
    }

    private fun getShoppingRecommendations(entry: CarbonEntry): List<Recommendation> {
        val recs = mutableListOf<Recommendation>()

        if (entry.shoppingScore > 15) {
            recs.add(
                Recommendation(
                    id = "shop_reduce",
                    title = "Practice Mindful Shopping",
                    description = "Before buying, ask: Do I really need this? Can I borrow or buy second-hand? India's growing thrift culture (OLX, Meesho refurbished) helps reduce waste.",
                    category = "shopping",
                    timeframe = "short_term",
                    reason = "Every ₹100 of consumer spending represents approximately 0.5 kg of CO₂ across the product lifecycle. At ₹${String.format("%.0f", entry.shoppingSpendRupees)}/month, reducing by 20% saves both money and emissions.",
                    impactLevel = "medium",
                    potentialSavingKgCO2 = entry.shoppingScore * 0.20,
                    potentialSavingRupees = entry.shoppingSpendRupees * 0.20
                )
            )
        }

        if (entry.onlineOrdersCount > 5) {
            recs.add(
                Recommendation(
                    id = "shop_online",
                    title = "Consolidate Online Orders",
                    description = "Club your purchases into fewer orders. Each delivery generates ~1.2 kg CO₂ from packaging and last-mile delivery. Avoid single-item orders.",
                    category = "shopping",
                    timeframe = "short_term",
                    reason = "With ${entry.onlineOrdersCount} orders/month, you generate ~${String.format("%.1f", entry.onlineOrdersCount * 1.2)} kg CO₂ from delivery alone. Consolidating into 2-3 orders could cut delivery emissions by 60%.",
                    impactLevel = "medium",
                    potentialSavingKgCO2 = entry.onlineOrdersCount * 1.2 * 0.60,
                    potentialSavingRupees = 0.0
                )
            )
        }

        recs.add(
            Recommendation(
                id = "shop_bags",
                title = "Carry Reusable Bags & Bottles",
                description = "Keep cloth bags in your vehicle/bag. Use steel or glass water bottles. Say no to single-use plastics at shops and restaurants.",
                category = "shopping",
                timeframe = "short_term",
                reason = "India produces 3.5 million tonnes of plastic waste annually. Each reusable bag replaces ~170 plastic bags over its lifetime, preventing both waste and production emissions.",
                impactLevel = "low",
                potentialSavingKgCO2 = 2.0
            )
        )

        return recs
    }
}
