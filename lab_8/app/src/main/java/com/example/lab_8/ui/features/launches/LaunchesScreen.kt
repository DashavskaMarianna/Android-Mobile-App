package ui.features.launches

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
fun LaunchesScreen(
    vm: LaunchesViewModel,
    onOpenLaunch: (String) -> Unit,
    onOpenRockets: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val st = vm.state.collectAsState().value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("SpaceX Launches") },
                actions = {
                    TextButton(onClick = onOpenRockets) { Text("Rockets") }
                    TextButton(onClick = onOpenSettings) { Text("Settings") }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = vm::load) { Text("↻") }
        }
    ) { pad ->
        Column(Modifier.padding(pad).padding(16.dp)) {

            if (st.loading) LinearProgressIndicator(Modifier.fillMaxWidth())

            st.error?.let { Text("Error: $it", color = MaterialTheme.colorScheme.error) }

            Spacer(Modifier.height(12.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(st.items) { launch ->
                    Card(onClick = { onOpenLaunch(launch.id) }) {
                        Column(Modifier.padding(12.dp)) {
                            Text(launch.name, style = MaterialTheme.typography.titleMedium)
                            Text(launch.dateUtc, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}
