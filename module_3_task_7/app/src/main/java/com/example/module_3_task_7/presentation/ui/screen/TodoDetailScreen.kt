package com.example.module_3_task_7.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TodoDetailScreen(
    title: String,
    description: String,
    isCompleted: Boolean,
    onBackClick: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Детали задачи", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        Text("Заголовок: $title", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Описание: $description")
        Spacer(modifier = Modifier.height(8.dp))
        Text("Статус: ${if (isCompleted) "Выполнено" else "Не выполнено"}")

        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onBackClick) {
            Text("Назад")
        }
    }
}