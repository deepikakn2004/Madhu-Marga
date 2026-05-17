package com.example.madhu_marga.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.madhu_marga.data.models.InspectionLog
import com.example.madhu_marga.ui.viewmodels.MadhuViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HiveDetailScreen(
    hiveId: String,
    viewModel: MadhuViewModel,
    onBack: () -> Unit
) {
    val logs by viewModel.getLogsForHive(hiveId).collectAsState(initial = emptyList())
    val hives by viewModel.allHives.collectAsState(initial = emptyList())
    val hive = hives.find { it.hiveId == hiveId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Hive: $hiveId") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        if (hive == null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Hive not found")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text("Hive Information", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            InfoRow("Location", hive.location)
                            InfoRow("Type", hive.hiveType)
                            InfoRow("Colony Strength", hive.colonyStrength)
                            val date = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(hive.installationDate))
                            InfoRow("Installed", date)
                        }
                    }
                }

                item {
                    Text("Inspection History", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    if (logs.isEmpty()) {
                        Text(
                            "No inspections recorded for this hive.",
                            modifier = Modifier.padding(vertical = 16.dp),
                            color = Color.Gray
                        )
                    }
                }

                items(logs) { log ->
                    LogItem(log)
                }
            }
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Color.Gray)
        Text(value, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun LogItem(log: InspectionLog) {
    val date = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(log.date))
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(date, fontWeight = FontWeight.Bold)
                Text("Score: ${log.healthScore}%", color = MaterialTheme.colorScheme.primary)
            }
            Spacer(Modifier.height(8.dp))
            Text("Notes: ${log.notes}", fontSize = 14.sp)
            if (log.pestsObserved) {
                Text("⚠️ Pests observed", color = Color.Red, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
