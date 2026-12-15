package com.example.todolist.module2

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.booleanResource
import com.example.todolist.R

// 2.1. Знак вопроса разрешает передать null.
@Composable
fun Hello(name: String?) {
    Text(if (name == null) "Имя не задано" else "Привет, $name!")
}

// 2.2. Один и тот же код под тремя конфигурациями Android Studio.
@Preview(name = "portrait", showSystemUi = true, device = "spec:width=360dp,height=800dp")
@Preview(name = "landscape", showSystemUi = true, device = "spec:width=800dp,height=360dp,orientation=landscape")
@Preview(
    name = "round", showSystemUi = true, showBackground = true, backgroundColor = 0xFFFFFF00,
    device = "spec:width=200dp,height=200dp,isRound=true"
)
@Composable
fun HelloPreview() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Hello("Андрей")
    }
}

// 2.3
@Preview(showBackground = true, widthDp = 360)
@Composable
fun TextExamples() {
    val intro = stringResource(R.string.compose_intro)
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            intro, color = Color.Green, fontSize = 16.sp,
            fontStyle = FontStyle.Italic, textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Text(intro, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text(
            intro, modifier = Modifier.background(Color.Green), color = Color.Black,
            style = TextStyle(
                textIndent = TextIndent(firstLine = 48.sp),
                fontSize = 24.sp, textDecoration = TextDecoration.Underline
            )
        )
    }
}

// 2.4
@Preview(showBackground = true)
@Composable
fun GrayButton() {
    var clicks by rememberSaveable { mutableIntStateOf(0) }
    Button(
        onClick = { clicks++ },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, Color.Gray),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray, contentColor = Color.Black)
    ) {
        Text(if (clicks == 0) "Нажми на меня" else "Нажатий: $clicks")
    }
}

// 2.5. Внутреннему Box остаётся 100 − 2 × 16 = 68 dp по высоте.
@Preview(showBackground = true)
@Composable
fun Initials() {
    Box(
        Modifier.fillMaxWidth().height(100.dp).background(Color.LightGray).padding(vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            Modifier.fillMaxHeight().aspectRatio(1f).background(Color(0xFFFF5722), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("АБ", color = Color.Black)
        }
    }
}

@Composable
fun BasicsScreen() {
    val noName = booleanResource(R.bool.no_name)
    Column(
        Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Hello(if (noName) null else "Андрей")
        Hello(if (noName) "Андрей" else null)
        TextExamples()
        GrayButton()
        Initials()
    }
}
