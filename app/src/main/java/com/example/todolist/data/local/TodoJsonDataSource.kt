package com.example.todolist.data.local

import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.JsonParseException
import com.google.gson.reflect.TypeToken

// На Android текст приходит из assets, в JVM-тесте — из того же файла на диске.
class TodoJsonDataSource(private val readJson: () -> String) {
    fun getTodos(): List<TodoItemDto> {
        val json = readJson()
        val type = object : TypeToken<List<TodoItemDto>>() {}.type
        return try {
            requireNotNull(Gson().fromJson<List<TodoItemDto>>(json, type))
        } catch (e: JsonParseException) {
            throw IllegalArgumentException("Некорректный JSON", e)
        }
    }
}
