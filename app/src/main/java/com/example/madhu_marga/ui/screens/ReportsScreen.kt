package com.example.madhu_marga.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.madhu_marga.ui.viewmodels.MadhuViewModel
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportsScreen(viewModel: MadhuViewModel, onBack: () -> Unit) {
    val hives by viewModel.allHives.collectAsState(initial = emptyList())
    val harvests by viewModel.allHarvests.collectAsState(initial = emptyList())
    val logs by viewModel.allLogs.collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reports & Analytics") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Harvest Productivity (Monthly)", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            
            Card(
                modifier = Modifier.fillMaxWidth().height(220.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    val harvestValues = harvests.take(5).map { it.quantity.toFloat() }.reversed()
                    if (harvestValues.isNotEmpty()) {
                        SimpleBarChart(values = harvestValues)
                    } else {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("Record harvests to see trends", color = Color.Gray)
                        }
                    }
                }
            }

            Text("Key Statistics", fontSize = 18.sp, fontWeight = FontWeight.Bold)

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatCard("Total Hives", "${hives.size}", Modifier.weight(1f))
                StatCard("Total Harvest", "${String.format(Locale.getDefault(), "%.1f", harvests.sumOf { it.quantity })}kg", Modifier.weight(1f))
            }

            val avgHealth = if (logs.isNotEmpty()) logs.map { it.healthScore }.average().toInt() else 0
            val pestHives = logs.filter { it.pestsObserved }.map { it.hiveId }.distinct().size

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatCard("Avg Health", "$avgHealth%", Modifier.weight(1f))
                StatCard("Pest Alerts", if (pestHives > 0) "$pestHives Hives" else "None", Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text("Colony Performance Summary", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    if (hives.isEmpty()) {
                        Text("No hives registered.", color = Color.Gray)
                    } else {
                        hives.forEachIndexed { index, hive ->
                            val latestLog = logs.filter { it.hiveId == hive.hiveId }.maxByOrNull { it.date }
                            val status = when {
                                latestLog == null -> "No Data"
                                latestLog.healthScore > 80 -> "Excellent"
                                latestLog.healthScore > 50 -> "Good"
                                else -> "Needs Attention"
                            }
                            val color = when (status) {
                                "Excellent" -> Color(0xFF388E3C)
                                "Good" -> Color(0xFFFBC02D)
                                "Needs Attention" -> Color(0xFFD32F2F)
                                else -> Color.Gray
                            }
                            PerformanceRow(hive.hiveId, status, color)
                            if (index < hives.size - 1) {
                                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SimpleBarChart(values: List<Float>) {
    val primaryColor = MaterialTheme.colorScheme.primary
    Canvas(modifier = Modifier.fillMaxSize()) {
        val maxVal = values.maxOrNull() ?: 1f
        val spaceBetweenBars = 20.dp.toPx()
        val barWidth = (size.width - (values.size - 1) * spaceBetweenBars) / values.size
        
        values.forEachIndexed { index, value ->
            val barHeight = (value / maxVal) * size.height
            drawRect(
                color = primaryColor,
                topLeft = Offset(
                    x = index * (barWidth + spaceBetweenBars),
                    y = size.height - barHeight
                ),
                size = Size(barWidth, barHeight)
            )
        }
    }
}

@Composable
fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(label, fontSize = 12.sp, color = Color.Gray)
            Text(value, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PerformanceRow(name: String, status: String, color: Color) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(name, fontWeight = FontWeight.Medium)
        Text(status, color = color, fontWeight = FontWeight.Bold)
    }
}
