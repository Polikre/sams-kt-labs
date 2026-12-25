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
import com.example.todolist.module2.*
import com.example.todolist.module3.CounterScreen
import com.example.todolist.module3.LessonsScreen
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

private val sections = mapOf(
    "lessons" to "3.1–2, 6   Карточки и тема",
    "counter" to "3.3–4   Жизненный цикл и счётчик",
    "Details" to "3.5   Открыть Details",
    "todos" to "3.7–8   Список задач",
    "basics" to "2.1–5   Текст, кнопка и инициалы",
    "layouts" to "2.6–7   Круги и контакты",
    "water" to "2.8–9   Трекер воды",
    "cart" to "2.10   Корзина"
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
                Text("Это экран Details. Кнопка «Назад» вернёт к списку практических заданий.",
                    modifier = Modifier.padding(24.dp))
            }
            composable("basics") { BasicsScreen() }
            composable("layouts") { LayoutsScreen() }
            composable("water") { WaterTracker() }
            composable("cart") { ShoppingCartScreen() }
            composable("lessons") { LessonsScreen(width) }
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
        Text("Практика Compose", style = MaterialTheme.typography.headlineMedium)
        for ((route, title) in sections) {
            if (route == "basics" || route == "lessons") {
                Text(if (route == "basics") "Модуль 2" else "Модуль 3",
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.titleMedium)
            }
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
