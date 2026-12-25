package com.example.todolist.module3

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.todolist.R

data class Lesson(val title: String, val description: String, @param:DrawableRes val image: Int)

private val lessons = listOf(
    Lesson("Kotlin", "Знак ? в String? разрешает передавать null.", R.drawable.ic_code),
    Lesson("Compose", "Функция описывает интерфейс для текущих данных.", R.drawable.ic_book),
    Lesson("Modifier", "Порядок фона и отступа меняет видимую область.", R.drawable.ic_code),
    Lesson("Состояние", "Чтение State позволяет Compose отслеживать изменения.", R.drawable.ic_book),
    Lesson("Рекомпозиция", "Проверь, что пересчёт экрана не меняет сумму.", R.drawable.ic_check),
    Lesson("LazyColumn", "Создаёт элементы по мере необходимости.", R.drawable.ic_code),
    Lesson("Activity", "Посмотри события при повороте в Logcat.", R.drawable.ic_check),
    Lesson("ViewModel", "Хранит данные экрана при смене конфигурации.", R.drawable.ic_book),
    Lesson("Навигация", "Назад снимает верхний экран со стека.", R.drawable.ic_code),
    Lesson("Репозиторий", "Скрывает способ получения задач.", R.drawable.ic_book),
    Lesson("StateFlow", "Новый подписчик получает текущее значение.", R.drawable.ic_code),
    Lesson("Тесты", "После действия сравни результат с ожиданием.", R.drawable.ic_check)
)

@Composable
private fun LessonCard(lesson: Lesson, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Image(painterResource(lesson.image), null, Modifier.size(36.dp))
            Spacer(Modifier.width(16.dp))
            Column {
                Text(lesson.title, style = MaterialTheme.typography.titleMedium)
                Text(lesson.description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
fun LessonsScreen(width: WindowWidthSizeClass) {
    var selected by rememberSaveable { mutableStateOf(lessons.first().title) }
    val twoColumns = when (width) {
        WindowWidthSizeClass.Compact -> false
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> true
        else -> false
    }

    Row(Modifier.fillMaxSize().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        LazyColumn(
            Modifier.weight(1f), contentPadding = PaddingValues(vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Text(
                    if (twoColumns) "Две колонки" else "Одна колонка",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            items(lessons, key = { it.title }) { lesson ->
                LessonCard(lesson) { selected = lesson.title }
                if (!twoColumns && selected == lesson.title) {
                    Text("Выбрано для повторения", color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp))
                }
            }
        }
        if (twoColumns) {
            val current = lessons.first { it.title == selected }
            Column(
                Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Выбрано для повторения", color = MaterialTheme.colorScheme.primary)
                Image(painterResource(current.image), null, Modifier.size(72.dp))
                Text(current.title, style = MaterialTheme.typography.headlineMedium)
                Text(current.description)
            }
        }
    }
}
