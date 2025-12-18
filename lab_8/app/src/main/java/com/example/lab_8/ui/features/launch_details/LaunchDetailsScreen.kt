package ui.features.launch_details

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.ExperimentalMaterial3Api


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LaunchDetailsScreen(
    vm: LaunchDetailsViewModel,
    onBack: () -> Unit
) {
    val st = vm.state.collectAsState().value
    var apiKey by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Launch details") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("Back") }
                }
            )
        }
    ) { pad ->
        Column(Modifier.padding(pad).padding(16.dp)) {

            st.item?.let { launch ->
                Text(launch.name, style = MaterialTheme.typography.headlineSmall)
                Spacer(Modifier.height(8.dp))
                Text(launch.dateUtc)
                Spacer(Modifier.height(8.dp))
                Text(launch.details ?: "No details")
            }

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = apiKey,
                onValueChange = { apiKey = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Gemini API Key") }
            )

            Spacer(Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { vm.askGemini(apiKey); showDialog = true },
                    enabled = apiKey.isNotBlank() && st.item != null
                ) { Text("AI Summary") }

                OutlinedButton(onClick = vm::load) { Text("Reload") }
            }

            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    confirmButton = {
                        TextButton(onClick = { showDialog = false }) { Text("OK") }
                    },
                    title = { Text("Gemini response") },
                    text = {
                        if (st.aiLoading) {
                            CircularProgressIndicator()
                        } else {
                            Text(st.aiText ?: "No text")
                        }
                    }
                )
            }
        }
    }
}
