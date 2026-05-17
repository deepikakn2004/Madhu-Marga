package com.example.madhu_marga.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.madhu_marga.data.models.Flora
import com.example.madhu_marga.ui.viewmodels.MadhuViewModel
import java.util.Calendar
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FloraCalendarScreen(viewModel: MadhuViewModel, onBack: () -> Unit) {
    val floraList by viewModel.allFlora.collectAsState(initial = emptyList())
    var showAddDialog by remember { mutableStateOf(false) }

    val currentMonth = Calendar.getInstance().getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.getDefault())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Flora Calendar") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Observation")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = "Nearby Nectar Sources",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(text = "Current Month: $currentMonth", fontSize = 14.sp, color = Color.Gray)
            
            Spacer(modifier = Modifier.height(16.dp))

            if (floraList.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No flora observations recorded.", color = Color.Gray)
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(floraList) { flora ->
                        FloraCard(flora)
                    }
                }
            }
        }

        if (showAddDialog) {
            AddFloraDialog(
                onDismiss = { showAddDialog = false },
                onConfirm = { name, type, period ->
                    viewModel.insertFlora(Flora(name = name, nectarType = type, bloomingPeriod = period))
                    showAddDialog = false
                }
            )
        }
    }
}

@Composable
fun AddFloraDialog(onDismiss: () -> Unit, onConfirm: (String, String, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("") }
    var period by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Flora Observation") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Plant Name") })
                OutlinedTextField(value = type, onValueChange = { type = it }, label = { Text("Nectar/Pollen Type") })
                OutlinedTextField(value = period, onValueChange = { period = it }, label = { Text("Blooming Period") })
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(name, type, period) }, enabled = name.isNotBlank()) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
fun FloraCard(flora: Flora) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.LocalFlorist, contentDescription = null, tint = Color(0xFF4CAF50), modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(flora.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("Type: ${flora.nectarType}", fontSize = 12.sp)
                Text("Blooming: ${flora.bloomingPeriod}", fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
