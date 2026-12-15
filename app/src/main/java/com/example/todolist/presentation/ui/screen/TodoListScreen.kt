package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.todolist.presentation.ui.component.TodoCard
import com.example.todolist.presentation.viewmodel.TodoViewModel

@Composable
fun TodoListScreen(model: TodoViewModel, onOpen: (Int) -> Unit) {
    val state by model.state.collectAsStateWithLifecycle()
    when {
        state.loading -> CircularProgressIndicator()
        state.error != null -> Text(state.error.orEmpty(), Modifier.padding(16.dp))
        state.items.isEmpty() -> Text("Задач пока нет", Modifier.padding(16.dp))
        else -> LazyColumn(
            Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(state.items, key = { it.id }) { item ->
                TodoCard(
                    item = item,
                    onOpen = { onOpen(item.id) },
                    onToggle = { model.toggle(item.id) }
                )
            }
        }
    }
}
