package com.example.lab_8.ui.features.rockets

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.ExperimentalMaterial3Api


@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun RocketsScreen(
    vm: RocketsViewModel,
    onBack: () -> Unit
) {
    val st = vm.state.collectAsState().value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Rockets") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("Back") }
                },
                actions = {
                    TextButton(onClick = vm::load) { Text("Refresh") }
                }
            )
        }
    ) { pad ->
        Column(Modifier.padding(pad).padding(16.dp)) {

            if (st.loading) LinearProgressIndicator(Modifier.fillMaxWidth())

            st.error?.let {
                Spacer(Modifier.height(8.dp))
                Text("Error: $it", color = MaterialTheme.colorScheme.error)
            }

            Spacer(Modifier.height(12.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(st.items) { rocket ->
                    Card {
                        Column(Modifier.padding(12.dp)) {
                            Text(rocket.name, style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(4.dp))
                            Text(
                                rocket.description ?: "No description",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }
    }
}