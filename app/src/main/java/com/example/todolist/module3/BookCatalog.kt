package com.example.todolist.module3

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.todolist.R

data class Book(
    val title: String,
    val description: String,
    @param:DrawableRes val image: Int,
    val summary: String
)

private val books = listOf(
    Book("Капитанская дочка", "Александр Пушкин · Повесть", R.drawable.story,
        "Молодой офицер Пётр Гринёв отправляется служить в Белогорскую крепость, где знакомится с Машей Мироновой."),
    Book("Отцы и дети", "Иван Тургенев · Роман", R.drawable.novel,
        "Аркадий Кирсанов возвращается домой вместе с другом Евгением Базаровым. В семье начинаются споры о взглядах двух поколений."),
    Book("Шинель", "Николай Гоголь · Повесть", R.drawable.story,
        "Петербургский чиновник копит деньги на новую шинель. Долгожданная покупка меняет привычный ход его жизни."),
    Book("Обломов", "Иван Гончаров · Роман", R.drawable.novel,
        "Андрей Штольц пытается вернуть друга Илью Обломова к деятельной жизни и знакомит его с Ольгой Ильинской."),
    Book("Дубровский", "Александр Пушкин · Роман", R.drawable.novel,
        "После ссоры двух помещиков Владимир Дубровский теряет родовое имение и решает отомстить обидчику."),
    Book("Ася", "Иван Тургенев · Повесть", R.drawable.story,
        "На берегу Рейна рассказчик знакомится с молодым художником Гагиным и его сестрой Асей."),
    Book("Детство", "Лев Толстой · Повесть", R.drawable.story,
        "Николенька Иртеньев вспоминает родной дом, первые уроки и отъезд в Москву."),
    Book("Идиот", "Фёдор Достоевский · Роман", R.drawable.novel,
        "Князь Мышкин возвращается в Петербург после долгого лечения в Швейцарии и попадает в круг семьи Епанчиных."),
    Book("Герой нашего времени", "Михаил Лермонтов · Роман", R.drawable.novel,
        "Характер Печорина раскрывается через рассказы о встречах с ним и записи из его дневника."),
    Book("Нос", "Николай Гоголь · Повесть", R.drawable.story,
        "Однажды утром майор Ковалёв обнаруживает, что его нос исчез. Вскоре он встречает его на улице в мундире."),
    Book("Белые ночи", "Фёдор Достоевский · Повесть", R.drawable.story,
        "Петербургский мечтатель знакомится с Настенькой. За четыре ночи они рассказывают друг другу о своей жизни."),
    Book("Воскресение", "Лев Толстой · Роман", R.drawable.novel,
        "На судебном заседании князь Нехлюдов узнаёт в подсудимой Катюшу Маслову и решает помочь ей.")
)

@Composable
private fun BookCard(book: Book, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Image(painterResource(book.image), null, Modifier.size(44.dp, 56.dp))
            Spacer(Modifier.width(16.dp))
            Column {
                Text(book.title, style = MaterialTheme.typography.titleMedium)
                Text(book.description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
fun BookCatalog(width: WindowWidthSizeClass) {
    var selected by rememberSaveable { mutableStateOf<String?>(null) }
    val twoColumns = when (width) {
        WindowWidthSizeClass.Compact -> false
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> true
        else -> false
    }

    Row(Modifier.fillMaxSize().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        LazyColumn(
            Modifier.weight(1f), contentPadding = PaddingValues(vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(books, key = { it.title }) { book ->
                BookCard(book) { selected = book.title }
                if (!twoColumns && selected == book.title) {
                    Text(book.summary, modifier = Modifier.padding(12.dp))
                }
            }
        }
        if (twoColumns) {
            val current = books.find { it.title == selected } ?: books.first()
            Column(
                Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Image(painterResource(current.image), null, Modifier.size(66.dp, 84.dp))
                Text(current.title, style = MaterialTheme.typography.headlineMedium)
                Text(current.description, color = MaterialTheme.colorScheme.primary)
                Text(current.summary)
            }
        }
    }
}
