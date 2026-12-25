package com.example.todolist

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class PracticeUiTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun greetingsAndButton() {
        compose.onNodeWithText("2.1–5   Текст, кнопка и инициалы").performScrollTo().performClick()
        compose.onNodeWithText("Привет, Андрей!").assertIsDisplayed()
        compose.onNodeWithText("Имя не задано").assertIsDisplayed()
        compose.onNodeWithText("Нажми на меня").performScrollTo().performClick()
        compose.onNodeWithText("Нажатий: 1").assertIsDisplayed()
        compose.onNodeWithText("АБ").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun circlesAndContactLayouts() {
        compose.onNodeWithText("2.6–7   Круги и контакты").performScrollTo().performClick()
        compose.onNodeWithContentDescription("Оранжевый круг").assertIsDisplayed()
        compose.onNodeWithContentDescription("Фиолетовый овал").performScrollTo().assertIsDisplayed()
        compose.onNodeWithText("Мобильный телефон: ---").performScrollTo().assertIsDisplayed()
        compose.onNodeWithContentDescription("Избранное").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun counterSurvivesRecreation() {
        compose.onNodeWithText("3.3–4   Жизненный цикл и счётчик").performScrollTo().performClick()
        compose.onNodeWithText("Увеличить").performClick()
        compose.activityRule.scenario.recreate()
        compose.onNodeWithText("Счётчик: 1").assertIsDisplayed()
    }

    @Test
    fun emptyCartHidesRemoveButton() {
        compose.onNodeWithText("2.10   Корзина").performScrollTo().performClick()
        repeat(3) { compose.onNodeWithText("Удалить товар").performClick() }
        compose.onNodeWithText("Удалить товар").assertDoesNotExist()
        compose.onNodeWithText("Товаров на сумму: 0 рублей").assertIsDisplayed()
        compose.onNodeWithText("Добавить товар").performClick()
        compose.onNodeWithText("Удалить товар").assertIsDisplayed()
    }

    @Test
    fun homeAndDetails() {
        compose.onNodeWithText("3.5   Открыть Details").performScrollTo().performClick()
        compose.onNodeWithText("Это экран Details", substring = true).assertIsDisplayed()
        compose.onNodeWithText("Назад").performClick()
        compose.onNodeWithText("Практика Compose").assertExists()
    }
}
