package com.example.lab7.ui.theme.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab7.data.model.TriviaQuestion

@Composable
fun QuestionCard(
    question: TriviaQuestion,
    isRevealed: Boolean,
    onToggle: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggle() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(text = question.question, style = MaterialTheme.typography.titleMedium)
            if (isRevealed) {
                Spacer(Modifier.height(6.dp))
                Text("Відповідь: ${question.answer}")
            } else {
                Spacer(Modifier.height(6.dp))
                Text("Натисни, щоб побачити відповідь")
            }
        }
    }
}
