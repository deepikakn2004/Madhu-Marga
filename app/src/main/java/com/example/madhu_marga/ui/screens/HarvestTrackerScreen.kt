package com.example.madhu_marga.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.madhu_marga.data.models.Harvest
import com.example.madhu_marga.ui.viewmodels.MadhuViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HarvestTrackerScreen(viewModel: MadhuViewModel, onBack: () -> Unit) {
    val harvests by viewModel.allHarvests.collectAsState(initial = emptyList())
    val hives by viewModel.allHives.collectAsState(initial = emptyList())
    
    var showAddDialog by remember { mutableStateOf(false) }
    var harvestToDelete by remember { mutableStateOf<Harvest?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Harvest Tracker") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Harvest")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            val totalHarvest = harvests.sumOf { it.quantity }
            val goal = 1000.0
            val progress = (totalHarvest / goal).coerceIn(0.0, 1.0).toFloat()

            // Season Progress
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Season Honey Production", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxWidth().height(8.dp),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.surface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("${String.format(Locale.getDefault(), "%.1f", totalHarvest)}kg / ${goal.toInt()}kg Goal", fontSize = 12.sp)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("Recent Collections", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            if (harvests.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No harvests recorded yet.", color = Color.Gray)
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(harvests) { harvest ->
                        HarvestItem(harvest, onDelete = { harvestToDelete = harvest })
                    }
                }
            }
        }

        if (showAddDialog) {
            AddHarvestDialog(
                hives = hives,
                onDismiss = { showAddDialog = false },
                onConfirm = { hiveId, quantity ->
                    viewModel.insertHarvest(Harvest(hiveId = hiveId, quantity = quantity))
                    showAddDialog = false
                }
            )
        }

        if (harvestToDelete != null) {
            AlertDialog(
                onDismissRequest = { harvestToDelete = null },
                title = { Text("Delete Harvest") },
                text = { Text("Are you sure you want to delete this harvest record?") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            harvestToDelete?.let { viewModel.deleteHarvest(it) }
                            harvestToDelete = null
                        }
                    ) {
                        Text("Delete", color = Color.Red)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { harvestToDelete = null }) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}

@Composable
fun AddHarvestDialog(
    hives: List<com.example.madhu_marga.data.models.Hive>,
    onDismiss: () -> Unit,
    onConfirm: (String, Double) -> Unit
) {
    var selectedHiveId by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add New Harvest") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Box {
                    OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
                        Text(if (selectedHiveId.isEmpty()) "Select Hive" else selectedHiveId)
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
                OutlinedTextField(
                    value = quantity,
                    onValueChange = { quantity = it },
                    label = { Text("Quantity (kg)") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(selectedHiveId, quantity.toDoubleOrNull() ?: 0.0) },
                enabled = selectedHiveId.isNotEmpty() && quantity.isNotEmpty()
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
fun HarvestItem(harvest: Harvest, onDelete: () -> Unit) {
    val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    val dateString = sdf.format(Date(harvest.date))

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(harvest.hiveId, fontWeight = FontWeight.Bold)
                Text(dateString, fontSize = 12.sp, color = Color.Gray)
            }
            Text("${harvest.quantity} kg", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Gray.copy(alpha = 0.5f))
            }
        }
    }
}
