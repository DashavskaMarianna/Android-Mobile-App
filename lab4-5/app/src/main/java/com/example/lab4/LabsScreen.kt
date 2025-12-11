package com.example.lab4

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LabsScreen(
    subjectTitle: String,
    labs: List<LabEntity>,
    onBack: () -> Unit,
    onStatusChange: (LabEntity, LabStatus) -> Unit,
    onCommentChange: (LabEntity, String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(subjectTitle) },
                navigationIcon = {
                    IconButton(onClick = onBack) { Text("←") }
                }
            )
        }
    ) { padd ->
        LazyColumn(
            contentPadding = padd,
            modifier = Modifier.fillMaxSize()
        ) {
            items(
                items = labs,
                key = { it.id }   // ✅ стабільний ключ
            ) { lab ->
                LabCard(
                    lab = lab,
                    onStatusChange = { st -> onStatusChange(lab, st) },
                    onCommentChange = { c -> onCommentChange(lab, c) }
                )
            }
        }
    }
}

@Composable
private fun LabCard(
    lab: LabEntity,
    onStatusChange: (LabStatus) -> Unit,
    onCommentChange: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .padding(12.dp)
            .fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(lab.title, style = MaterialTheme.typography.titleMedium)

            Spacer(Modifier.height(8.dp))

            // Статус
            var expanded by remember { mutableStateOf(false) }
            Box {
                OutlinedButton(onClick = { expanded = true }) {
                    Text("Статус: ${lab.status}")
                }
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    LabStatus.values().forEach { st ->
                        DropdownMenuItem(
                            text = { Text(st.name) },
                            onClick = {
                                expanded = false
                                onStatusChange(st)
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            // ✅ Коментар без локального remember()
            OutlinedTextField(
                value = lab.comment,
                onValueChange = { onCommentChange(it) },
                label = { Text("Коментар") },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
