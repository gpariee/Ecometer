package com.ecometer.app.ui.screens.recommendations

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ecometer.app.data.repository.CarbonRepository
import com.ecometer.app.domain.model.Recommendation
import com.ecometer.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecommendationScreen(
    entryId: Long,
    repository: CarbonRepository,
    onNavigateBack: () -> Unit
) {
    val viewModel = remember { RecommendationViewModel(entryId, repository) }
    val uiState by viewModel.uiState.collectAsState()

    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("All", "Short Term", "Medium Term", "Long Term")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AI Recommendations") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { innerPadding ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Column(modifier = Modifier.padding(innerPadding)) {
                // Tab selector
                ScrollableTabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = MaterialTheme.colorScheme.surface,
                    edgePadding = 16.dp
                ) {
                    tabs.forEachIndexed { index, tab ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = { Text(tab) }
                        )
                    }
                }

                val filteredRecs = when (selectedTab) {
                    1 -> uiState.recommendations.filter { it.timeframe == "short_term" }
                    2 -> uiState.recommendations.filter { it.timeframe == "medium_term" }
                    3 -> uiState.recommendations.filter { it.timeframe == "long_term" }
                    else -> uiState.recommendations
                }

                if (filteredRecs.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                Icons.Default.EmojiNature,
                                null,
                                modifier = Modifier.size(64.dp),
                                tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                            )
                            Spacer(Modifier.height(12.dp))
                            Text(
                                "Great job! No recommendations for this category.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(filteredRecs) { rec ->
                            RecommendationCard(rec)
                        }
                        item { Spacer(Modifier.height(16.dp)) }
                    }
                }
            }
        }
    }
}

@Composable
private fun RecommendationCard(recommendation: Recommendation) {
    var expanded by remember { mutableStateOf(false) }

    val categoryColor = when (recommendation.category) {
        "electricity" -> ElectricityColor
        "water" -> WaterColor
        "fuel" -> FuelColor
        "food" -> FoodColor
        "shopping" -> ShoppingColor
        else -> MaterialTheme.colorScheme.primary
    }

    val categoryIcon = when (recommendation.category) {
        "electricity" -> Icons.Default.ElectricBolt
        "water" -> Icons.Default.WaterDrop
        "fuel" -> Icons.Default.LocalGasStation
        "food" -> Icons.Default.Restaurant
        "shopping" -> Icons.Default.ShoppingCart
        else -> Icons.Default.Eco
    }

    val timeframeLabel = when (recommendation.timeframe) {
        "short_term" -> "⚡ Short Term"
        "medium_term" -> "📅 Medium Term"
        "long_term" -> "🎯 Long Term"
        else -> recommendation.timeframe
    }

    val impactColor = when (recommendation.impactLevel) {
        "high" -> ScorePoor
        "medium" -> ScoreAverage
        "low" -> ScoreGood
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = categoryColor.copy(alpha = 0.1f),
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        Icon(categoryIcon, null, tint = categoryColor, modifier = Modifier.size(22.dp))
                    }
                }
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        recommendation.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            timeframeLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = impactColor.copy(alpha = 0.1f)
                        ) {
                            Text(
                                "${recommendation.impactLevel.replaceFirstChar { it.uppercase() }} Impact",
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = impactColor
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(10.dp))

            Text(
                recommendation.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Potential savings
            if (recommendation.potentialSavingKgCO2 > 0 || recommendation.potentialSavingRupees > 0) {
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    if (recommendation.potentialSavingKgCO2 > 0) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Green40.copy(alpha = 0.1f)
                        ) {
                            Text(
                                "Save ~${String.format("%.1f", recommendation.potentialSavingKgCO2)} kg CO₂",
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Medium,
                                color = Green40
                            )
                        }
                    }
                    if (recommendation.potentialSavingRupees > 0) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Teal40.copy(alpha = 0.1f)
                        ) {
                            Text(
                                "Save ~₹${String.format("%.0f", recommendation.potentialSavingRupees)}",
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Medium,
                                color = Teal40
                            )
                        }
                    }
                }
            }

            // Why section
            Spacer(Modifier.height(8.dp))
            TextButton(
                onClick = { expanded = !expanded },
                contentPadding = PaddingValues(0.dp)
            ) {
                Icon(
                    if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text("Why this recommendation?", style = MaterialTheme.typography.labelMedium)
            }

            AnimatedVisibility(visible = expanded) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    ),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        recommendation.reason,
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
