package com.example.todolist

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import com.example.todolist.module3.LessonsScreen
import com.example.todolist.presentation.ui.theme.PracticeTheme
import org.junit.Rule
import org.junit.Test

class LessonsTest {
    @get:Rule val compose = createComposeRule()

    @Test
    fun compactListScrollsToLastLesson() {
        compose.setContent { PracticeTheme { LessonsScreen(WindowWidthSizeClass.Compact) } }
        compose.onNodeWithText("Одна колонка").assertIsDisplayed()
        compose.onNodeWithText("Compose").performClick()
        compose.onAllNodesWithText("Compose").assertCountEquals(1)
        compose.onNode(hasScrollToIndexAction()).performScrollToNode(hasText("Тесты"))
        compose.onNodeWithText("Тесты").assertIsDisplayed()
    }

    private fun checkTwoColumns(width: WindowWidthSizeClass) {
        compose.setContent { PracticeTheme { LessonsScreen(width) } }
        compose.onNodeWithText("Две колонки").assertIsDisplayed()
        compose.onNodeWithText("Compose").performClick()
        // Один заголовок в карточке, второй в правой колонке.
        compose.onAllNodesWithText("Compose").assertCountEquals(2)
        compose.onAllNodesWithText("Kotlin").assertCountEquals(1)
    }

    @Test
    fun mediumShowsSelectedLesson() = checkTwoColumns(WindowWidthSizeClass.Medium)

    @Test
    fun expandedShowsSelectedLesson() = checkTwoColumns(WindowWidthSizeClass.Expanded)
}
