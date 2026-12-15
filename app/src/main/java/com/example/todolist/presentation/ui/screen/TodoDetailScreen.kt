package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.todolist.presentation.viewmodel.TodoViewModel

@Composable
fun TodoDetailScreen(model: TodoViewModel, id: Int, onBack: () -> Unit) {
    val state by model.state.collectAsStateWithLifecycle()
    val item = state.items.find { it.id == id }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text("Назад") }
        when {
            state.loading -> CircularProgressIndicator()
            state.error != null -> Text(state.error.orEmpty())
            item == null -> Text("Задача не найдена")
            else -> {
                Text(item.title, style = MaterialTheme.typography.headlineMedium)
                Text(item.description)
                Text(
                    if (item.isCompleted) "Выполнено" else "Не выполнено",
                    color = if (item.isCompleted) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.error
                )
            }
        }
    }
}
