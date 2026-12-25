package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoRepositoryImpl(private val source: TodoJsonDataSource) : TodoRepository {
    private var cache: List<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> {
        val saved = cache
        if (saved != null) return saved
        val items = withContext(Dispatchers.IO) {
            source.getTodos().map { it.toDomain() }
        }
        cache = items
        return items
    }

    override suspend fun toggleTodo(id: Int) {
        cache = getTodos().map { item ->
            if (item.id == id) item.copy(isCompleted = !item.isCompleted)
            else item
        }
    }
}
