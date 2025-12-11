package com.example.lab7.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun WelcomeScreen(
    onStart: (String) -> Unit
) {
    var topic by remember { mutableStateOf("") }
    val quickTopics = listOf("Космос", "Фільми", "Історія України")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Trivia App", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = topic,
            onValueChange = { topic = it },
            label = { Text("Введіть тему") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { onStart(topic) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Почати гру")
        }

        Divider()

        Text("Або вибери тему швидко:")

        quickTopics.forEach { t ->
            OutlinedButton(
                onClick = { onStart(t) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(t)
            }
        }
    }
}
