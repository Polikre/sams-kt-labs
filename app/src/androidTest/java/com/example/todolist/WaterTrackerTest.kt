package com.example.todolist

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import com.example.todolist.module2.WaterTracker
import com.example.todolist.presentation.ui.theme.PracticeTheme
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class WaterTrackerTest {
    @get:Rule val compose = createComposeRule()

    @Before
    fun start() {
        compose.setContent { PracticeTheme { WaterTracker() } }
    }

    private fun drink(glasses: Int) {
        repeat(glasses) { compose.onNodeWithText("+250 мл").performClick() }
    }

    @Test
    fun addAccumulatesWater() {
        compose.onNodeWithText("+250 мл").assertIsDisplayed()
        drink(2)
        compose.onNodeWithText("500 мл").assertIsDisplayed()
    }

    @Test
    fun finishDayClearsWaterAndCreditsExactlySixGlasses() {
        drink(6)
        compose.onNodeWithText("1500 мл").assertIsDisplayed()
        compose.onNodeWithText("Завершить день").assertIsDisplayed().performClick()
        compose.onNodeWithText("0 мл").assertIsDisplayed()
        compose.onNodeWithText("Дней подряд: 1").assertIsDisplayed()
    }

    @Test
    fun consecutiveDaysAndBrokenStreak() {
        for ((glasses, days) in listOf(6 to 1, 7 to 2, 5 to 0)) {
            drink(glasses)
            compose.onNodeWithText("Завершить день").performClick()
            compose.onNodeWithText("Дней подряд: $days").assertIsDisplayed()
        }
    }
}
