package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import java.io.IOException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class TodoUiState(
    val loading: Boolean = true,
    val items: List<TodoItem> = emptyList(),
    val error: String? = null
)

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodo: ToggleTodoUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(TodoUiState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                _state.value = TodoUiState(loading = false, items = getTodos())
            } catch (e: IOException) {
                _state.value = TodoUiState(loading = false, error = "Не удалось прочитать todos.json")
            } catch (e: IllegalArgumentException) {
                _state.value = TodoUiState(loading = false, error = "Ошибка формата todos.json")
            }
        }
    }

    fun toggle(id: Int) {
        viewModelScope.launch {
            toggleTodo(id)
            _state.value = TodoUiState(loading = false, items = getTodos())
        }
    }
}
