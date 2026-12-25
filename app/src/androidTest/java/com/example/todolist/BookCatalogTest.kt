package com.example.todolist

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import com.example.todolist.module3.BookCatalog
import com.example.todolist.presentation.ui.theme.PracticeTheme
import org.junit.Rule
import org.junit.Test

class BookCatalogTest {
    @get:Rule val compose = createComposeRule()

    @Test
    fun compactListShowsSummaryAndScrollsToLastBook() {
        compose.setContent { PracticeTheme { BookCatalog(WindowWidthSizeClass.Compact) } }
        compose.onNodeWithText("Отцы и дети").performClick()
        compose.onNodeWithText("Аркадий Кирсанов", substring = true).assertIsDisplayed()
        compose.onAllNodesWithText("Отцы и дети").assertCountEquals(1)
        compose.onNode(hasScrollToIndexAction()).performScrollToNode(hasText("Воскресение"))
        compose.onNodeWithText("Воскресение").assertIsDisplayed()
    }

    private fun checkTwoColumns(width: WindowWidthSizeClass) {
        compose.setContent { PracticeTheme { BookCatalog(width) } }
        compose.onAllNodesWithText("Капитанская дочка").assertCountEquals(2)
        compose.onNodeWithText("Отцы и дети").performClick()
        compose.onAllNodesWithText("Отцы и дети").assertCountEquals(2)
        compose.onAllNodesWithText("Капитанская дочка").assertCountEquals(1)
    }

    @Test
    fun mediumShowsSelectedBook() = checkTwoColumns(WindowWidthSizeClass.Medium)

    @Test
    fun expandedShowsSelectedBook() = checkTwoColumns(WindowWidthSizeClass.Expanded)
}
