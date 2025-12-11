package com.example.lab7.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab7.ui.theme.components.QuestionCard
import com.example.lab7.viewmodel.TriviaUiState
import androidx.compose.material.icons.filled.ArrowBack
import com.example.lab7.viewmodel.TriviaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(
    topic: String,
    vm: TriviaViewModel = viewModel(),
    onBack: () -> Unit = {}
) {
    val state by vm.state.collectAsState()
    val revealed by vm.revealed.collectAsState()

    LaunchedEffect(topic) { vm.load(topic) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Тема: $topic") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = androidx.compose.material.icons.Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->

        when (val s = state) {
            TriviaUiState.Idle -> {
                Box(
                    Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Вибери тему")
                }
            }

            TriviaUiState.Loading -> {
                Box(
                    Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is TriviaUiState.Error -> {
                Box(
                    Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Помилка: ${s.message}")
                }
            }

            is TriviaUiState.Success -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    itemsIndexed(s.questions) { index, q ->
                        QuestionCard(
                            question = q,
                            isRevealed = revealed.contains(index),
                            onToggle = { vm.toggleReveal(index) }
                        )
                    }
                }
            }
        }
    }
}
