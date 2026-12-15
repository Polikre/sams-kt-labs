package com.example.todolist.module2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todolist.R

// 2.6. Обе картинки используют один вектор.
@Preview
@Composable
fun CornerCircle() {
    Box(Modifier.size(240.dp, 120.dp).background(Color.Black), contentAlignment = Alignment.TopEnd) {
        Image(painterResource(R.drawable.circle), contentDescription = "Оранжевый круг")
    }
}

@Preview
@Composable
fun StretchedCircle() {
    Image(
        painterResource(R.drawable.circle), contentDescription = "Фиолетовый овал",
        modifier = Modifier.size(240.dp, 120.dp).background(Color.Blue),
        alignment = Alignment.Center, contentScale = ContentScale.FillBounds,
        colorFilter = ColorFilter.tint(Color(0xFF812C90))
    )
}

// 2.7. Данные встречаются в трёх макетах, поэтому вынесены из вёрстки.
private data class Contact(
    val name: String, val middle: String, val surname: String,
    val phone: String?, val address: String
)

private val contacts = listOf(
    Contact("Евгений", "Андреевич", "Лукашин", "+7 495 495 95 95",
        "г. Москва, 3-я улица Строителей, д. 25, кв. 12"),
    Contact("Василий", "Егорович", "Кузякин", null,
        "Ивановская область, дер. Крутово, д. 4"),
    Contact("Людмила", "Прокофьевна", "Калугина", "+7 495 788 78 78",
        "Москва, Большая Никитская, д. 43, кв. 290")
)

@Composable
private fun ContactColumn(person: Contact, modifier: Modifier, alignment: Alignment.Horizontal) {
    Column(modifier, horizontalAlignment = alignment) {
        Text("Имя: ${person.name}")
        Text("Отчество: ${person.middle}")
        Text("Фамилия: ${person.surname}")
        Text("Мобильный телефон: ${person.phone ?: "---"}")
        Text("Адрес: ${person.address}")
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
fun SingleContact() {
    ContactColumn(contacts.first(), Modifier.fillMaxWidth(), Alignment.Start)
}

@Preview(showBackground = true, widthDp = 360)
@Composable
fun ContactList() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        for (person in contacts) {
            ContactColumn(
                person, Modifier.fillMaxWidth().background(Color.LightGray).padding(8.dp),
                Alignment.CenterHorizontally
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
fun ContactRow() {
    Row(
        Modifier.fillMaxWidth().background(Color.LightGray).padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ContactColumn(contacts.first(), Modifier.weight(1f), Alignment.CenterHorizontally)
        Image(painterResource(R.drawable.ic_star), "Избранное", Modifier.size(28.dp))
    }
}

@Composable
fun LayoutsScreen() {
    Column(
        Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        CornerCircle()
        StretchedCircle()
        SingleContact()
        CompositionLocalProvider(LocalContentColor provides Color.Black) {
            ContactList()
            ContactRow()
        }
    }
}
