package com.example.madhu_marga.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Hive
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.madhu_marga.data.models.Hive
import com.example.madhu_marga.ui.viewmodels.MadhuViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HiveListScreen(
    viewModel: MadhuViewModel,
    onHiveClick: (String) -> Unit,
    onAddHiveClick: () -> Unit,
    onBack: () -> Unit
) {
    val hives by viewModel.allHives.collectAsState(initial = emptyList())
    var hiveToDelete by remember { mutableStateOf<Hive?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Hives") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddHiveClick) {
                Icon(Icons.Default.Add, contentDescription = "Add Hive")
            }
        }
    ) { padding ->
        if (hives.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.Hive,
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                        tint = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("No hives registered yet.", color = Color.Gray)
                    TextButton(onClick = onAddHiveClick) {
                        Text("Add your first hive")
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(hives) { hive ->
                    HiveCard(
                        hive = hive, 
                        onClick = { onHiveClick(hive.hiveId) },
                        onDelete = { hiveToDelete = hive }
                    )
                }
            }
        }

        if (hiveToDelete != null) {
            AlertDialog(
                onDismissRequest = { hiveToDelete = null },
                title = { Text("Delete Hive") },
                text = { Text("Are you sure you want to delete ${hiveToDelete?.hiveId}? All associated logs will remain but won't be linked.") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            hiveToDelete?.let { viewModel.deleteHive(it) }
                            hiveToDelete = null
                        }
                    ) {
                        Text("Delete", color = Color.Red)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { hiveToDelete = null }) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}

@Composable
fun HiveCard(hive: Hive, onClick: () -> Unit, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Hive,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = hive.hiveId, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text(text = "Location: ${hive.location}", fontSize = 14.sp, color = Color.Gray)
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Gray.copy(alpha = 0.6f))
            }
        }
    }
}
