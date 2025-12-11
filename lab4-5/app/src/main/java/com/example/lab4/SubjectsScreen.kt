package com.example.lab4

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectsScreen(
    subjects: List<SubjectEntity>,
    onSubjectClick: (SubjectEntity) -> Unit
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Мої предмети") }) }) { padd ->
        LazyColumn(
            contentPadding = padd,
            modifier = Modifier.fillMaxSize()
        ) {
            items(subjects) { s ->
                Card(
                    modifier = Modifier
                        .padding(12.dp)
                        .fillMaxWidth()
                        .clickable { onSubjectClick(s) }
                ) {
                    Text(
                        text = s.title,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }
        }
    }
}
