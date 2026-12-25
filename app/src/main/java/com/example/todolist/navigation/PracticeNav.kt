package com.example.todolist.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.todolist.module3.CounterScreen
import com.example.todolist.module3.BookCatalog
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

private val sections = mapOf(
    "books" to "Каталог книг",
    "counter" to "Счётчик",
    "Details" to "О коллекции",
    "todos" to "Список задач"
)

@Composable
fun PracticeNav(width: WindowWidthSizeClass, todoModel: TodoViewModel, modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val entry by navController.currentBackStackEntryAsState()
    val route = entry?.destination?.route
    val title = sections[route]

    Column(modifier.fillMaxSize()) {
        if (title != null) {
            Row(Modifier.padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = { navController.popBackStack() }) { Text("Назад") }
                Text(title, style = MaterialTheme.typography.titleMedium)
            }
            HorizontalDivider()
        }
        NavHost(navController, startDestination = "Home", modifier = Modifier.weight(1f)) {
            composable("Home") {
                Home(onOpen = { routeName -> navController.navigate(routeName) })
            }
            composable("Details") {
                Text("В коллекции собраны романы и повести русских писателей XIX века. В каталоге у каждой книги есть краткая аннотация.",
                    modifier = Modifier.padding(24.dp))
            }
            composable("books") { BookCatalog(width) }
            composable("counter") { CounterScreen() }
            composable("todos") {
                TodoListScreen(todoModel, onOpen = { id -> navController.navigate("todo/$id") })
            }
            composable("todo/{id}", arguments = listOf(navArgument("id") { type = NavType.IntType })) {
                val id = requireNotNull(it.arguments).getInt("id")
                TodoDetailScreen(todoModel, id, onBack = { navController.popBackStack() })
            }
        }
    }
}

@Composable
private fun Home(onOpen: (String) -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Книжная полка", style = MaterialTheme.typography.headlineMedium)
        for ((route, title) in sections) {
            FilledTonalButton(
                onClick = { onOpen(route) },
                modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp),
                shape = MaterialTheme.shapes.medium
            ) {
                Text(title, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}
