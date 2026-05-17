package com.example.madhu_marga.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.madhu_marga.data.models.Hive
import com.example.madhu_marga.ui.viewmodels.MadhuViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HiveRegisterScreen(viewModel: MadhuViewModel, onBack: () -> Unit) {
    var hiveId by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var hiveType by remember { mutableStateOf("Langstroth") }
    var colonyStrength by remember { mutableStateOf("Medium") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Register New Hive") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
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
            OutlinedTextField(
                value = hiveId,
                onValueChange = { hiveId = it },
                label = { Text("Hive ID / Name") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = location,
                onValueChange = { location = it },
                label = { Text("Location (GPS or Landmark)") },
                modifier = Modifier.fillMaxWidth()
            )

            Text("Hive Type", fontWeight = FontWeight.Bold)
            val types = listOf("Langstroth", "Top Bar", "Warre", "Other")
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                types.forEach { type ->
                    FilterChip(
                        selected = hiveType == type,
                        onClick = { hiveType = type },
                        label = { Text(type) }
                    )
                }
            }

            Text("Initial Colony Strength", fontWeight = FontWeight.Bold)
            val strengths = listOf("Weak", "Medium", "Strong")
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                strengths.forEach { strength ->
                    FilterChip(
                        selected = colonyStrength == strength,
                        onClick = { colonyStrength = strength },
                        label = { Text(strength) }
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    if (hiveId.isNotBlank()) {
                        viewModel.insertHive(
                            Hive(
                                hiveId = hiveId,
                                location = location,
                                hiveType = hiveType,
                                colonyStrength = colonyStrength,
                                queenStatus = "Unknown"
                            )
                        )
                        onBack()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                enabled = hiveId.isNotBlank()
            ) {
                Text("Register Hive")
            }
        }
    }
}
