package com.example.todolist.module2

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

const val GLASS_ML = 250
const val GOAL_ML = 1500

fun nextStreak(waterMl: Int, days: Int): Int =
    if (waterMl >= GOAL_ML) days + 1 else 0

@Composable
fun WaterTracker() {
    var waterMl by rememberSaveable { mutableIntStateOf(0) }
    var days by rememberSaveable { mutableIntStateOf(0) }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Text("Трекер воды", style = MaterialTheme.typography.headlineMedium)
        Text("$waterMl мл", style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.primary)
        LinearProgressIndicator(
            progress = { (waterMl.toFloat() / GOAL_ML).coerceAtMost(1f) },
            modifier = Modifier.fillMaxWidth(0.8f)
        )
        Text("Цель на день — $GOAL_ML мл")
        Button(onClick = { waterMl += GLASS_ML }) {
            Text("+$GLASS_ML мл")
        }
        OutlinedButton(onClick = {
            days = nextStreak(waterMl, days)
            waterMl = 0
        }) {
            Text("Завершить день")
        }
        Text("Дней подряд: $days", style = MaterialTheme.typography.titleMedium)
    }
}
