package com.example.todolist

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import java.io.File

class TodoTest {
    private val source = TodoJsonDataSource { File("src/main/assets", it).inputStream() }
    private val repository = TodoRepositoryImpl(source)
    private val getTodos = GetTodosUseCase(repository)
    private val toggleTodo = ToggleTodoUseCase(repository)

    @Test
    fun loadsThreeTasksFromJson() = runTest {
        val tasks = getTodos()
        assertEquals(3, tasks.size)
        assertEquals(listOf(1, 2, 3), tasks.map { it.id })
        assertEquals("Купить молоко", tasks.first().title)
        assertTrue(tasks[1].isCompleted)
    }

    @Test
    fun toggleChangesOnlyTheRequestedIdAndIsReversible() = runTest {
        val before = getTodos()
        toggleTodo(1)
        val after = getTodos()
        assertFalse(before.first().isCompleted)
        assertTrue(after.first().isCompleted)
        assertEquals(before.drop(1), after.drop(1))
        toggleTodo(1)
        assertEquals(before, getTodos())
    }

    @Test
    fun emptyArrayIsValid() {
        val data = TodoJsonDataSource { "[]".byteInputStream() }
        assertTrue(data.getTodos().isEmpty())
    }

    @Test
    fun rejectsBrokenOrAmbiguousTasks() {
        val task = """{"id":1,"title":"Чтение","description":"Две главы","isCompleted":true}"""
        for (json in listOf("", "[", "[null]", "[{}]", "[$task,$task]")) {
            val data = TodoJsonDataSource { json.byteInputStream() }
            assertThrows(IllegalArgumentException::class.java) { data.getTodos() }
        }
    }

    @Test
    fun missingIdDoesNotChangeTheList() = runTest {
        val before = getTodos()
        toggleTodo(999)
        assertEquals(before, getTodos())
    }
}
