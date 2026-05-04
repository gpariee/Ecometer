package com.ecometer.app.ui.screens.input

import androidx.compose.animation.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.ecometer.app.data.repository.CarbonRepository
import com.ecometer.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InputScreen(
    repository: CarbonRepository,
    onNavigateToScore: (Long) -> Unit
) {
    val viewModel = remember { InputViewModel(repository) }
    val uiState = viewModel.uiState

    LaunchedEffect(uiState.savedEntryId) {
        uiState.savedEntryId?.let { onNavigateToScore(it) }
    }

    val steps = listOf("Electricity", "Water", "Fuel", "Food", "Shopping", "Details")
    val stepIcons = listOf(
        Icons.Default.ElectricBolt,
        Icons.Default.WaterDrop,
        Icons.Default.LocalGasStation,
        Icons.Default.Restaurant,
        Icons.Default.ShoppingCart,
        Icons.Default.LocationCity
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Calculate Footprint") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        bottomBar = {
            Surface(
                shadowElevation = 8.dp,
                color = MaterialTheme.colorScheme.surface
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (uiState.currentStep > 0) {
                        OutlinedButton(
                            onClick = { viewModel.previousStep() },
                            modifier = Modifier.weight(1f).height(52.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Back")
                        }
                    }
                    Button(
                        onClick = {
                            if (uiState.currentStep < 5) {
                                viewModel.nextStep()
                            } else {
                                viewModel.calculateAndSave()
                            }
                        },
                        modifier = Modifier
                            .weight(if (uiState.currentStep > 0) 1f else 1f)
                            .height(52.dp),
                        shape = RoundedCornerShape(12.dp),
                        enabled = !uiState.isLoading
                    ) {
                        if (uiState.isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = MaterialTheme.colorScheme.onPrimary,
                                strokeWidth = 2.dp
                            )
                        } else if (uiState.currentStep < 5) {
                            Text("Next")
                            Spacer(Modifier.width(4.dp))
                            Icon(Icons.Default.ArrowForward, null, modifier = Modifier.size(18.dp))
                        } else {
                            Icon(Icons.Default.Calculate, null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Calculate")
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Step indicator
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                steps.forEachIndexed { index, step ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.weight(1f)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (index <= uiState.currentStep)
                                MaterialTheme.colorScheme.primary
                            else
                                MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.size(32.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                Icon(
                                    stepIcons[index],
                                    contentDescription = step,
                                    modifier = Modifier.size(18.dp),
                                    tint = if (index <= uiState.currentStep)
                                        MaterialTheme.colorScheme.onPrimary
                                    else
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(
                            step,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (index <= uiState.currentStep)
                                MaterialTheme.colorScheme.primary
                            else
                                MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1
                        )
                    }
                }
            }

            // Progress bar
            LinearProgressIndicator(
                progress = (uiState.currentStep + 1) / 6f,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )

            Spacer(Modifier.height(16.dp))

            // Form content
            AnimatedContent(
                targetState = uiState.currentStep,
                transitionSpec = {
                    slideInHorizontally { if (targetState > initialState) it else -it } + fadeIn() togetherWith
                            slideOutHorizontally { if (targetState > initialState) -it else it } + fadeOut()
                },
                label = "step_content"
            ) { step ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    when (step) {
                        0 -> ElectricityStep(viewModel)
                        1 -> WaterStep(viewModel)
                        2 -> FuelStep(viewModel)
                        3 -> FoodStep(viewModel)
                        4 -> ShoppingStep(viewModel)
                        5 -> DetailsStep(viewModel)
                    }
                    Spacer(Modifier.height(80.dp))
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String, subtitle: String, icon: ImageVector, color: androidx.compose.ui.graphics.Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(shape = RoundedCornerShape(10.dp), color = color.copy(alpha = 0.1f), modifier = Modifier.size(40.dp)) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                Icon(icon, null, tint = color, modifier = Modifier.size(22.dp))
            }
        }
        Spacer(Modifier.width(12.dp))
        Column {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun InputField(value: String, onValueChange: (String) -> Unit, label: String, suffix: String = "", icon: ImageVector? = null) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = icon?.let { { Icon(it, null) } },
        suffix = if (suffix.isNotEmpty()) {{ Text(suffix) }} else null,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        singleLine = true
    )
}

@Composable
private fun ElectricityStep(viewModel: InputViewModel) {
    SectionHeader("Electricity", "Enter your monthly electricity consumption", Icons.Default.ElectricBolt, ElectricityColor)
    Spacer(Modifier.height(8.dp))
    InputField(viewModel.uiState.electricityBill, { viewModel.updateField("electricityBill", it) }, "Electricity Bill", "₹", Icons.Default.CurrencyRupee)
    Text("OR", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(vertical = 4.dp))
    InputField(viewModel.uiState.electricityUnits, { viewModel.updateField("electricityUnits", it) }, "Units Consumed", "kWh", Icons.Default.Speed)
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Info, null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.width(8.dp))
            Text("Enter either bill amount or units. You can find units on your electricity bill.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun WaterStep(viewModel: InputViewModel) {
    SectionHeader("Water", "Enter your monthly water consumption", Icons.Default.WaterDrop, WaterColor)
    Spacer(Modifier.height(8.dp))
    InputField(viewModel.uiState.waterBill, { viewModel.updateField("waterBill", it) }, "Water Bill", "₹", Icons.Default.CurrencyRupee)
    Text("OR", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(vertical = 4.dp))
    InputField(viewModel.uiState.waterUsage, { viewModel.updateField("waterUsage", it) }, "Water Usage", "litres/day", Icons.Default.WaterDrop)
}

@Composable
private fun FuelStep(viewModel: InputViewModel) {
    SectionHeader("Fuel", "Enter your monthly vehicle fuel consumption", Icons.Default.LocalGasStation, FuelColor)
    Spacer(Modifier.height(8.dp))
    InputField(viewModel.uiState.petrolLitres, { viewModel.updateField("petrolLitres", it) }, "Petrol", "litres/month")
    InputField(viewModel.uiState.dieselLitres, { viewModel.updateField("dieselLitres", it) }, "Diesel", "litres/month")
    InputField(viewModel.uiState.cngKg, { viewModel.updateField("cngKg", it) }, "CNG", "kg/month")
    InputField(viewModel.uiState.evCharging, { viewModel.updateField("evCharging", it) }, "EV Charging", "kWh/month")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FoodStep(viewModel: InputViewModel) {
    SectionHeader("Food", "Tell us about your food habits", Icons.Default.Restaurant, FoodColor)
    Spacer(Modifier.height(8.dp))

    Text("Food Type", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Medium)
    val foodTypes = listOf("vegetarian" to "🥗 Vegetarian", "non_vegetarian" to "🍗 Non-Vegetarian", "vegan" to "🌱 Vegan", "eggetarian" to "🥚 Eggetarian")
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        foodTypes.forEach { (value, label) ->
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (viewModel.uiState.foodType == value)
                    MaterialTheme.colorScheme.primaryContainer
                else
                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                modifier = Modifier.fillMaxWidth()
                    .clickable { viewModel.updateField("foodType", value) }
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = viewModel.uiState.foodType == value,
                        onClick = { viewModel.updateField("foodType", value) }
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(label, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }

    Spacer(Modifier.height(8.dp))
    InputField(viewModel.uiState.foodWaste, { viewModel.updateField("foodWaste", it) }, "Food Waste", "kg/month", Icons.Default.DeleteOutline)
}

@Composable
private fun ShoppingStep(viewModel: InputViewModel) {
    SectionHeader("Shopping", "Your monthly shopping habits", Icons.Default.ShoppingCart, ShoppingColor)
    Spacer(Modifier.height(8.dp))
    InputField(viewModel.uiState.shoppingSpend, { viewModel.updateField("shoppingSpend", it) }, "Monthly Shopping Spend", "₹", Icons.Default.CurrencyRupee)
    InputField(viewModel.uiState.onlineOrders, { viewModel.updateField("onlineOrders", it) }, "Online Orders", "orders/month", Icons.Default.LocalShipping)
}

@Composable
private fun DetailsStep(viewModel: InputViewModel) {
    SectionHeader("Details", "Optional household details for better accuracy", Icons.Default.LocationCity, Teal40)
    Spacer(Modifier.height(8.dp))
    InputField(viewModel.uiState.householdMembers, { viewModel.updateField("householdMembers", it) }, "Household Members", "persons", Icons.Default.People)
    OutlinedTextField(
        value = viewModel.uiState.city,
        onValueChange = { viewModel.updateField("city", it) },
        label = { Text("City") },
        leadingIcon = { Icon(Icons.Default.LocationCity, null) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        singleLine = true
    )
    OutlinedTextField(
        value = viewModel.uiState.state,
        onValueChange = { viewModel.updateField("state", it) },
        label = { Text("State") },
        leadingIcon = { Icon(Icons.Default.Map, null) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        singleLine = true
    )
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Info, null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(8.dp))
            Text("These fields are optional but help improve accuracy and enable local leaderboard rankings.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
        }
    }
}
