# Модуль 3. Книжная полка

[Исходный код и тесты на GitHub](https://github.com/Polikre/sams-kt-labs) · [Запуск проекта](README.md)

Приложение использует одну Activity. Экраны реализованы на Kotlin с Jetpack Compose. Для списка задач выделены слои Presentation, Domain и Data.

| Задание | Реализация | Результат |
| --- | --- | --- |
| 3.1 | [BookCatalog.kt](app/src/main/java/com/example/todolist/module3/BookCatalog.kt) | LazyColumn выводит 12 книг. В каждой Card есть обложка, название, автор и жанр. |
| 3.2 | [Тема Material 3](app/src/main/java/com/example/todolist/presentation/ui/theme) | Светлая и тёмная палитры, шрифт PT Sans и формы с радиусами 6, 16 и 24 dp. |
| 3.3 | [MainActivity.kt](app/src/main/java/com/example/todolist/MainActivity.kt) | В Logcat с тегом PracticeLife регистрируются onCreate, onStart, onResume, onPause, onStop и onDestroy. |
| 3.4 | [Counter.kt](app/src/main/java/com/example/todolist/module3/Counter.kt) | CounterViewModel сохраняет значение при пересоздании Activity. |
| 3.5 | [PracticeNav.kt](app/src/main/java/com/example/todolist/navigation/PracticeNav.kt) | Кнопка «О коллекции» открывает Details из Home. Кнопка «Назад» возвращает на Home. |
| 3.6 | [BookCatalog.kt](app/src/main/java/com/example/todolist/module3/BookCatalog.kt) | Для Compact аннотация открывается под карточкой, для Medium и Expanded — справа от списка. При повороте сохраняется выбранная книга. |
| 3.7 | [Исходные данные](app/src/main/assets/todos.json) и [экраны задач](app/src/main/java/com/example/todolist/presentation/ui/screen) | Репозиторий читает три записи из JSON. Переключение статуса по id отражается в списке и на экране подробностей. Файл остаётся неизменным. |
| 3.8 | [TodoTest.kt](app/src/test/java/com/example/todolist/TodoTest.kt) и [TodoUiTest.kt](app/src/androidTest/java/com/example/todolist/TodoUiTest.kt) | Проверены загрузка трёх задач, изменение статуса, отображение заголовков, работа флажка и переход из списка к задаче и обратно. |

## Результаты проверок

Отладочная сборка прошла успешно. Все пять локальных тестов и девять тестов интерфейса прошли на проекте с Android SDK 36. Тесты интерфейса выполнялись на эмуляторе Android 15 (API 35). Дополнительные сценарии включают пустой массив, повреждённые записи, неизвестный id, выбор книги, прокрутку каталога, переходы и пересоздание Activity.
