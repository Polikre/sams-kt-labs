package com.example.todolist

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class PracticeUiTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun counterSurvivesRecreation() {
        compose.onNodeWithText("Счётчик").performScrollTo().performClick()
        repeat(2) { compose.onNodeWithText("Увеличить").performClick() }
        compose.activityRule.scenario.recreate()
        compose.onNodeWithText("Счётчик: 2").assertIsDisplayed()
        compose.onNodeWithText("Назад").performClick()
        compose.onNodeWithText("Счётчик").performClick()
        compose.onNodeWithText("Счётчик: 0").assertIsDisplayed()
    }

    @Test
    fun homeAndDetails() {
        compose.onNodeWithText("О коллекции").performScrollTo().performClick()
        compose.onNodeWithText("В коллекции собраны", substring = true).assertIsDisplayed()
        compose.onNodeWithText("Назад").performClick()
        compose.onNodeWithText("Книжная полка").assertIsDisplayed()
    }

    @Test
    fun selectedBookSurvivesRecreation() {
        compose.onNodeWithText("Каталог книг").performClick()
        compose.onNodeWithText("Отцы и дети").performClick()
        compose.activityRule.scenario.recreate()
        compose.onNodeWithText("Аркадий Кирсанов", substring = true).assertIsDisplayed()
    }
}
