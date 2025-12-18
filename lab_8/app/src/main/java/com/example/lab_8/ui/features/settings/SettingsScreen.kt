package com.example.lab_8.ui.features.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.ExperimentalMaterial3Api


@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun SettingsScreen(
    vm: SettingsViewModel,
    onBack: () -> Unit
) {
    val st = vm.state.collectAsState().value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("Back") }
                }
            )
        }
    ) { pad ->
        Column(Modifier.padding(pad).padding(16.dp)) {

            Text("App preferences", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(12.dp))

            Card {
                Column(Modifier.padding(12.dp)) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text("Auto refresh")
                            Text(
                                "Автоматично оновлювати дані при відкритті екранів",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Switch(
                            checked = st.autoRefresh,
                            onCheckedChange = vm::setAutoRefresh
                        )
                    }

                    Spacer(Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text("AI hints")
                            Text(
                                "Показувати підказки для Gemini-функцій",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Switch(
                            checked = st.showAiHints,
                            onCheckedChange = vm::setShowAiHints
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Text(
                "Для лаби цього достатньо: є окремий екран налаштувань + різні UI компоненти.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
