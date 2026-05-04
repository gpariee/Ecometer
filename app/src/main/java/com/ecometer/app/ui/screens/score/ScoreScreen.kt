package com.ecometer.app.ui.screens.score

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ecometer.app.data.repository.CarbonRepository
import com.ecometer.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScoreScreen(
    entryId: Long,
    repository: CarbonRepository,
    onNavigateToRecommendations: (Long) -> Unit,
    onNavigateBack: () -> Unit
) {
    val viewModel = remember { ScoreViewModel(entryId, repository) }
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Your Result") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Score Gauge
                val entry = uiState.entry!!
                val animatedScore by animateFloatAsState(
                    targetValue = entry.totalScore.toFloat(),
                    animationSpec = tween(1500, easing = EaseOutCubic),
                    label = "score"
                )

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(200.dp)
                ) {
                    val scoreColor = when (uiState.scoreRating) {
                        "Excellent" -> ScoreExcellent
                        "Good" -> ScoreGood
                        "Average" -> ScoreAverage
                        "Poor" -> ScorePoor
                        else -> ScoreBad
                    }
                    val sweepAngle by animateFloatAsState(
                        targetValue = (entry.totalScore.toFloat() / 800f * 270f).coerceAtMost(270f),
                        animationSpec = tween(1500, easing = EaseOutCubic),
                        label = "sweep"
                    )
                    Canvas(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                        val strokeWidth = 16.dp.toPx()
                        // Background arc
                        drawArc(
                            color = Color.Gray.copy(alpha = 0.15f),
                            startAngle = 135f,
                            sweepAngle = 270f,
                            useCenter = false,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
                            size = Size(size.width, size.height)
                        )
                        // Score arc
                        drawArc(
                            color = scoreColor,
                            startAngle = 135f,
                            sweepAngle = sweepAngle,
                            useCenter = false,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
                            size = Size(size.width, size.height)
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            String.format("%.1f", animatedScore),
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.Bold,
                            color = scoreColor
                        )
                        Text("kg CO₂/month", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }

                // Rating chip
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = when (uiState.scoreRating) {
                        "Excellent" -> ScoreExcellent
                        "Good" -> ScoreGood
                        "Average" -> ScoreAverage
                        else -> ScorePoor
                    }
                ) {
                    Text(
                        uiState.scoreRating,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                // Category Breakdown
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(1.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text("Category Breakdown", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(16.dp))

                        val categories = listOf(
                            Triple("Electricity", entry.electricityScore, ElectricityColor),
                            Triple("Water", entry.waterScore, WaterColor),
                            Triple("Fuel", entry.fuelScore, FuelColor),
                            Triple("Food", entry.foodScore, FoodColor),
                            Triple("Shopping", entry.shoppingScore, ShoppingColor)
                        )

                        categories.forEach { (name, score, color) ->
                            val percentage = uiState.categoryPercentages[name] ?: 0f
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(shape = RoundedCornerShape(4.dp), color = color, modifier = Modifier.size(12.dp)) {}
                                Spacer(Modifier.width(10.dp))
                                Text(name, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                                Text(
                                    "${String.format("%.1f", score)} kg",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    "${String.format("%.0f", percentage)}%",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.width(36.dp),
                                    textAlign = TextAlign.End
                                )
                            }
                            if (categories.last().first != name) {
                                Divider(
                                    modifier = Modifier.padding(start = 22.dp),
                                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                                )
                            }
                        }
                    }
                }

                // Target vs Current
                uiState.target?.let { target ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(1.dp)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text("Current vs Target", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(16.dp))

                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("Current", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text("${String.format("%.0f", entry.totalScore)}", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = ScoreAverage)
                                    Text("kg CO₂", style = MaterialTheme.typography.bodySmall)
                                }
                                Icon(Icons.Default.ArrowForward, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("Target", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text("${String.format("%.0f", target.targetScore)}", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = ScoreExcellent)
                                    Text("kg CO₂", style = MaterialTheme.typography.bodySmall)
                                }
                            }

                            Spacer(Modifier.height(16.dp))
                            Text("Weekly Goals", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Medium)
                            Spacer(Modifier.height(8.dp))

                            uiState.weeklyMilestones.forEach { (week, milestone) ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("Week $week", style = MaterialTheme.typography.bodyMedium)
                                    Text("${String.format("%.0f", milestone)} kg CO₂", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                                }
                            }
                        }
                    }
                }

                // CTA
                Button(
                    onClick = { onNavigateToRecommendations(entryId) },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Lightbulb, null)
                    Spacer(Modifier.width(8.dp))
                    Text("View Recommendations", style = MaterialTheme.typography.titleMedium)
                }

                Spacer(Modifier.height(8.dp))
            }
        }
    }
}
