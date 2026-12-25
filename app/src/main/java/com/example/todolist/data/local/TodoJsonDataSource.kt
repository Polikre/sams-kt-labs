package com.example.todolist.data.local

import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.JsonParseException
import com.google.gson.reflect.TypeToken
import java.io.InputStream

// В приложении файл открывает AssetManager, в JVM-тесте — File.
class TodoJsonDataSource(private val openFile: (String) -> InputStream) {
    fun getTodos(): List<TodoItemDto> {
        val json = openFile("todos.json").bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<TodoItemDto?>>() {}.type
        val tasks = try {
            val parsed: List<TodoItemDto?>? = Gson().fromJson(json, type)
            requireNotNull(parsed).requireNoNulls()
        } catch (e: JsonParseException) {
            throw IllegalArgumentException("Некорректный JSON", e)
        }
        // Gson может пропустить поля, а LazyColumn требует уникальных ключей.
        require(tasks.all { !it.title.isNullOrBlank() && !it.description.isNullOrBlank() })
        require(tasks.distinctBy { it.id }.size == tasks.size)
        return tasks
    }
}
