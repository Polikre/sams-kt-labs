package com.example.todolist.presentation.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.todolist.R

private val ptSans = FontFamily(
    Font(R.font.ptsans_regular),
    Font(R.font.ptsans_bold, FontWeight.Bold)
)

private fun style(size: Int, line: Int, weight: FontWeight = FontWeight.Normal) =
    TextStyle(fontFamily = ptSans, fontSize = size.sp, lineHeight = line.sp, fontWeight = weight)

val PracticeType = Typography(
    displaySmall = style(42, 48, FontWeight.Bold),
    headlineMedium = style(28, 34, FontWeight.Bold),
    titleLarge = style(22, 28, FontWeight.Bold),
    titleMedium = style(18, 24, FontWeight.Bold),
    bodyLarge = style(17, 23),
    bodyMedium = style(15, 20),
    labelLarge = style(16, 20, FontWeight.Bold),
    labelMedium = style(14, 18, FontWeight.Bold)
)
