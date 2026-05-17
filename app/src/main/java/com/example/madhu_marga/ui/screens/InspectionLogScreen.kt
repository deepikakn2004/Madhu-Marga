package com.example.madhu_marga.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.madhu_marga.data.models.InspectionLog
import com.example.madhu_marga.ui.viewmodels.MadhuViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InspectionLogScreen(viewModel: MadhuViewModel, onBack: () -> Unit) {
    val hives by viewModel.allHives.collectAsState(initial = emptyList())
    
    var selectedHiveId by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    
    var queenSeen by remember { mutableStateOf(false) }
    var honeyFlow by remember { mutableStateOf(0.5f) }
    var beeActivity by remember { mutableStateOf(0.5f) }
    var pestsObserved by remember { mutableStateOf(false) }
    var notes by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("New Inspection Log") },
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
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Hive Selection
            Text("Select Hive", fontWeight = FontWeight.Bold)
            Box {
                OutlinedButton(
                    onClick = { expanded = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (selectedHiveId.isEmpty()) "Choose a Hive" else selectedHiveId)
                }
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    hives.forEach { hive ->
                        DropdownMenuItem(
                            text = { Text(hive.hiveId) },
                            onClick = {
                                selectedHiveId = hive.hiveId
                                expanded = false
                            }
                        )
                    }
                }
            }

            Text("General Observations", fontSize = 18.sp, fontWeight = FontWeight.Bold)

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = queenSeen, onCheckedChange = { queenSeen = it })
                Text("Queen Bee Spotted?")
            }

            Text("Honey Flow Level")
            Slider(value = honeyFlow, onValueChange = { honeyFlow = it })

            Text("Bee Activity Level")
            Slider(value = beeActivity, onValueChange = { beeActivity = it })

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = pestsObserved, onCheckedChange = { pestsObserved = it })
                Text("Pests / Mites Observed?")
            }

            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Additional Notes & Observations") },
                modifier = Modifier.fillMaxWidth().height(120.dp)
            )

            // Simple AI Recommendation Logic
            if (beeActivity < 0.3f || pestsObserved || (!queenSeen && selectedHiveId.isNotEmpty())) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Smart Intervention Alert", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
                        Text(
                            if (pestsObserved) "Mites detected! Consider applying organic treatment."
                            else if (!queenSeen) "Queen not spotted. Monitor for queen cells or re-queen if necessary."
                            else "Low activity detected. Check for food stores or health issues.",
                            fontSize = 14.sp
                        )
                    }
                }
            }

            Button(
                onClick = {
                    if (selectedHiveId.isNotEmpty()) {
                        viewModel.insertInspectionLog(
                            InspectionLog(
                                hiveId = selectedHiveId,
                                queenSpotted = queenSeen,
                                honeyFlowLevel = honeyFlow,
                                beeActivityLevel = beeActivity,
                                pestsObserved = pestsObserved,
                                notes = notes,
                                healthScore = ((honeyFlow + beeActivity) * 50).toInt()
                            )
                        )
                        onBack()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                enabled = selectedHiveId.isNotEmpty()
            ) {
                Text("Save Inspection")
            }
        }
    }
}
