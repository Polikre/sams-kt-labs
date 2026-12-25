package com.example.todolist

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class TodoUiTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Before
    fun openList() {
        compose.onNodeWithText("3.7–8   Список задач").performScrollTo().performClick()
        // Чтение файла асинхронно. Ждём появления данных вместо паузы по таймеру.
        compose.waitUntil(5_000) {
            compose.onAllNodesWithTag("check-1").fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test
    fun allThreeTitlesComeFromJson() {
        compose.onNodeWithText("Купить молоко").assertIsDisplayed()
        compose.onNodeWithText("Позвонить маме").assertIsDisplayed()
        compose.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    @Test
    fun checkboxChangesStatusInListAndDetails() {
        compose.onNodeWithTag("check-1").assertIsOff().performClick().assertIsOn()
        compose.onNodeWithText("Купить молоко").performClick()
        compose.onNodeWithText("Выполнено").assertIsDisplayed()
        compose.activityRule.scenario.recreate()
        compose.onNodeWithText("Выполнено").assertIsDisplayed()
        compose.onNodeWithText("Назад").performClick()
        compose.onNodeWithTag("check-1").assertIsOn()
    }

    @Test
    fun listToDetailAndBack() {
        compose.onNodeWithText("Сделать ДЗ по Android").performClick()
        compose.onNodeWithText("Clean Architecture + Compose").assertIsDisplayed()
        compose.onNodeWithText("Не выполнено").assertIsDisplayed()
        compose.onNodeWithText("Назад").performClick()
        compose.onNodeWithTag("check-3").assertIsDisplayed()
        compose.onNodeWithText("Позвонить маме").assertIsDisplayed()
    }
}
