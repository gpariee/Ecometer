package com.ecometer.app.ui.screens.analytics

import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ecometer.app.data.repository.CarbonRepository
import com.ecometer.app.domain.model.*
import com.ecometer.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(repository: CarbonRepository) {
    val viewModel = remember { AnalyticsViewModel(repository) }
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Analytics", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        }
    ) { innerPadding ->
        if (uiState.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (uiState.entries.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.Analytics, null, Modifier.size(72.dp), tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
                    Spacer(Modifier.height(16.dp))
                    Text("No data yet", style = MaterialTheme.typography.titleLarge)
                    Text("Calculate your footprint to see analytics", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Summary stats
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                        StatMiniCard(Modifier.weight(1f), "Average", "${String.format("%.0f", uiState.analyticsData.averageScore)} kg", ScoreAverage)
                        StatMiniCard(Modifier.weight(1f), "Best", "${String.format("%.0f", uiState.analyticsData.bestScore)} kg", ScoreExcellent)
                        StatMiniCard(Modifier.weight(1f), "Entries", "${uiState.analyticsData.totalEntries}", Teal40)
                    }
                }

                // Period selector
                item {
                    val periods = listOf("Daily", "Weekly", "Monthly")
                    TabRow(
                        selectedTabIndex = uiState.selectedPeriod,
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        periods.forEachIndexed { index, label ->
                            Tab(
                                selected = uiState.selectedPeriod == index,
                                onClick = { viewModel.setPeriod(index) },
                                text = { Text(label) }
                            )
                        }
                    }
                }

                // Carbon Score Trend
                item {
                    ChartCard(
                        title = "Carbon Score Trend",
                        subtitle = "Your overall footprint over time",
                        data = uiState.analyticsData.scoreTrend,
                        color = Green40
                    )
                }

                // Electricity trend
                item {
                    ChartCard("Electricity Trend", "Monthly electricity CO₂", uiState.analyticsData.electricityTrend, ElectricityColor)
                }

                // Fuel trend
                item {
                    ChartCard("Fuel Trend", "Monthly fuel CO₂", uiState.analyticsData.fuelTrend, FuelColor)
                }

                // Insights
                item {
                    Text("Insights", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                }

                items(uiState.analyticsData.insights) { insight ->
                    InsightCard(insight)
                }

                item { Spacer(Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
private fun StatMiniCard(modifier: Modifier, label: String, value: String, color: Color) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = color)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun ChartCard(title: String, subtitle: String, data: List<TrendPoint>, color: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(12.dp))

            if (data.size >= 2) {
                SimpleLineChart(
                    data = data.map { it.value.toFloat() },
                    labels = data.map { it.label },
                    color = color,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Need more entries for chart", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
private fun SimpleLineChart(
    data: List<Float>,
    labels: List<String>,
    color: Color,
    modifier: Modifier = Modifier
) {
    val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
    val onSurface = MaterialTheme.colorScheme.onSurfaceVariant

    Canvas(modifier = modifier) {
        if (data.isEmpty()) return@Canvas
        val maxVal = data.max()
        val minVal = data.min()
        val range = if (maxVal == minVal) 1f else maxVal - minVal
        val padding = 8.dp.toPx()
        val chartWidth = size.width - padding * 2
        val chartHeight = size.height - padding * 2
        val stepX = chartWidth / (data.size - 1).coerceAtLeast(1)

        // Grid lines
        for (i in 0..3) {
            val y = padding + chartHeight * i / 3
            drawLine(surfaceVariant, Offset(padding, y), Offset(size.width - padding, y), strokeWidth = 1f)
        }

        // Line
        val path = Path()
        data.forEachIndexed { index, value ->
            val x = padding + stepX * index
            val y = padding + chartHeight * (1 - (value - minVal) / range)
            if (index == 0) path.moveTo(x, y)
            else path.lineTo(x, y)
        }
        drawPath(path, color, style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))

        // Dots
        data.forEachIndexed { index, value ->
            val x = padding + stepX * index
            val y = padding + chartHeight * (1 - (value - minVal) / range)
            drawCircle(color, radius = 4.dp.toPx(), center = Offset(x, y))
            drawCircle(Color.White, radius = 2.dp.toPx(), center = Offset(x, y))
        }
    }
}

@Composable
private fun InsightCard(insight: Insight) {
    val (icon, color) = when (insight.type) {
        InsightType.IMPROVEMENT -> Icons.Default.TrendingDown to ScoreExcellent
        InsightType.WARNING -> Icons.Default.TrendingUp to ScorePoor
        InsightType.ACHIEVEMENT -> Icons.Default.EmojiEvents to GoldColor
        InsightType.INFO -> Icons.Default.Info to MaterialTheme.colorScheme.primary
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.08f))
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, null, tint = color, modifier = Modifier.size(24.dp))
            Spacer(Modifier.width(12.dp))
            Column {
                Text(insight.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(insight.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
