package com.example.todolist

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Surface
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import com.example.todolist.presentation.viewmodel.TodoViewModel
import com.example.todolist.navigation.PracticeNav
import com.example.todolist.presentation.ui.theme.PracticeTheme

private const val TAG = "PracticeLife"

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        enableEdgeToEdge()
        setContent {
            PracticeTheme {
                Surface(Modifier.fillMaxSize()) {
                    val width = calculateWindowSizeClass(this).widthSizeClass
                    // Одна модель на Activity. И список, и детали видят одни данные.
                    val todoModel = viewModel<TodoViewModel> {
                        val files = application.assets
                        val source = TodoJsonDataSource {
                            files.open("todos.json").bufferedReader().use { it.readText() }
                        }
                        val repository = TodoRepositoryImpl(source)
                        TodoViewModel(GetTodosUseCase(repository), ToggleTodoUseCase(repository))
                    }
                    PracticeNav(width, todoModel, Modifier.safeDrawingPadding())
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy")
    }
}
