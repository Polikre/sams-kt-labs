# Практические задания по Android. Модули 2 и 3

[Исходный код и тесты на GitHub](https://github.com/Polikre/sams-kt-labs) · [Инструкция по запуску](README.md)

Оба модуля входят в приложение «Практика Compose». Запускать нужно конфигурацию `app`. На экране Home выберите группу заданий. Кнопка «Назад» возвращает на предыдущий экран. Для демонстрации вначале выведены задания модуля 3.

## Модуль 3

| № | Реализация | Контрольный пример |
|---|---|---|
| 1 | [Lessons.kt](app/src/main/java/com/example/todolist/module3/Lessons.kt), Lesson, LazyColumn, items, Card и Row | Прокрутка от Kotlin до карточки «Тесты». В каждой строке есть картинка и два текста. |
| 2 | [Тема Material 3](app/src/main/java/com/example/todolist/presentation/ui/theme), PT Sans, формы 6, 16 и 24 dp | Проверены светлая и тёмная схемы на экране карточек. Сохранена палитра Material Theme Builder из проекта. |
| 3 | [MainActivity](app/src/main/java/com/example/todolist/MainActivity.kt), Log.d с тегом PracticeLife | При остановке и возврате в журнале видны onPause, onStop, onStart, onResume. При повороте между onStop и onStart видны onDestroy и onCreate. |
| 4 | [CounterViewModel](app/src/main/java/com/example/todolist/module3/Counter.kt) | Два нажатия «Увеличить», поворот, значение остаётся 2. |
| 5 | [PracticeNav](app/src/main/java/com/example/todolist/navigation/PracticeNav.kt), Navigation Compose | Home → «Открыть Details» → текст о возврате → «Назад» → Home. |
| 6 | calculateWindowSizeClass и LessonsScreen | В портретной ориентации одна колонка, после поворота справа видны выбранные сведения о Compose. Отдельно проверена общая ветвь для Medium и Expanded. |
| 7 | [Задачи из JSON](app/src/main/assets/todos.json), слои Data, Domain и Presentation | Изначально отмечена вторая задача. Отметить «Купить молоко», открыть текст карточки, проверить «Выполнено» и вернуться. Отметка остаётся при повороте. |
| 8 | [TodoTest](app/src/test/java/com/example/todolist/TodoTest.kt) и [TodoUiTest](app/src/androidTest/java/com/example/todolist/TodoUiTest.kt) | Проверены три задачи, обратимое переключение по id, заголовки, чекбокс, переход к деталям и возврат. Дополнительно проверены неверный id, пустой массив, повреждённые записи и повторяющиеся ключи. |

## Модуль 2

Код находится в [module2](app/src/main/java/com/example/todolist/module2). Тесты трекера запускаются из [WaterTrackerTest](app/src/androidTest/java/com/example/todolist/WaterTrackerTest.kt).

| № | Реализация | Контрольный пример |
|---|---|---|
| 1 | Basics.kt, Hello | В обычной сборке первой идёт строка «Привет, Андрей!». С флагом `-PnoName` первой идёт «Имя не задано». |
| 2 | Basics.kt, HelloPreview | Три аннотации Preview с системным UI, включая круглый жёлтый экран 200 × 200 dp. Проверены код и компиляция. Для просмотра откройте Split в Android Studio. |
| 3 | strings.xml, TextExamples | Три оформления строки, включая многоточие и отступ первой строки 48 sp. |
| 4 | GrayButton | Серая кнопка, при нажатии надпись меняется на «Нажатий: 1». |
| 5 | Initials | Инициалы по центру в круге диаметром 68 dp. |
| 6 | Layouts.kt, circle.xml | Круг справа вверху, фиолетовый овал на синем фоне. |
| 7 | SingleContact, ContactList, ContactRow | Один контакт, три карточки и строка со звездой. Для отсутствующего телефона выводится «---». |
| 8 | WaterTracker | За шесть порций по 250 мл начисляется день после завершения. Сумма сбрасывается. |
| 9 | WaterTrackerTest, RulesTest | В трёх последовательных днях 6, 7 и 5 порций дают серию 1, 2 и 0. |
| 10 | Cart.kt, CartViewModel | Начальная сумма 306. При 500 уведомления нет, при переходе к 501 есть. После удаления всех товаров кнопка удаления исчезает. |

## Проверки

Сборки с именем и без имени, 8 тестов JVM и 14 тестов Android прошли на Gradle Wrapper 9.1.0. Эмулятор SamsungPractice35 использует Android 15 (API 35). Android Lint выдал 7 предупреждений о доступных обновлениях, ошибок нет. Проверки интерфейса выполнялись средствами Android SDK и Compose UI Test. Нажатие Run и отрисовка Preview в IDE не проверялись.

Файл JSON внутри APK задаёт начальные данные. Изменения хранятся в памяти общего репозитория и сбрасываются после завершения процесса. При удалении маршрута счётчика из стека его ViewModel освобождается. Дни в трекере закрывает пользователь.
