# Практика Compose

Проект SamsungPractice в папке `sams-kt-labs` открывается в Android Studio и подходит для модулей 2 и 3. После запуска выберите упражнение по номеру в меню. Приложение работает локально. Доступ к сети во время работы не нужен.

## Как запустить

1. Клонируйте [репозиторий](https://github.com/Polikre/sams-kt-labs) или распакуйте архив. В Android Studio откройте корневую папку проекта с файлом `settings.gradle.kts`.
2. В SDK Manager проверьте наличие Android SDK Platform 36 и Build Tools 36.0.0. Для Gradle можно оставить встроенный JDK Android Studio. Сборка проверена на JBR 25 с целевой версией байткода Java 17. Используются Gradle Wrapper 9.1.0, Android Gradle Plugin 9.0.1 и встроенная поддержка Kotlin.
3. Дождитесь Gradle Sync. При первой сборке нужен интернет для загрузки зависимостей.
4. Выберите конфигурацию `app`, устройство с Android 7.0 (API 24) или новее и нажмите Run.
5. Для задания 2.2 откройте `Basics.kt` в режиме Split или Design. Три аннотации Preview стоят над одной функцией HelloPreview.

## Где искать задания

Основной каталог кода — `app/src/main/java/com/example/todolist`. В Android Studio файл удобно искать двойным нажатием Shift.

| Задание | Что открыть |
| --- | --- |
| 2.1–2.3 | `module2/Basics.kt` и `app/src/main/res/values/strings.xml`. Функции Hello, HelloPreview и TextExamples. |
| 2.4–2.5 | В том же файле GrayButton и Initials. |
| 2.6–2.7 | `module2/Layouts.kt` и `app/src/main/res/drawable/circle.xml`. Прокрутите экран до строки со звездой. |
| 2.8–2.9 | `module2/WaterTracker.kt`, WaterTrackerTest и RulesTest. Шесть стаканов по 250 мл дают успешный день только после нажатия «Завершить день». |
| 2.10 | `module2/Cart.kt`. Сумма считается из списка, уведомление показывается при переходе от суммы не выше 500 ₽ к сумме выше 500 ₽. |
| 3.1–3.2 | `module3/Lessons.kt`, `presentation/ui/theme`, `res/font`. |
| 3.3–3.4 | `MainActivity.kt` и `module3/Counter.kt`. Фильтр Logcat — `tag:PracticeLife`. Увеличьте число и поверните экран. |
| 3.5 | `navigation/PracticeNav.kt`. Нажмите «Открыть Details» на главном экране и вернитесь назад. |
| 3.6 | `module3/Lessons.kt`. Выберите карточку Compose и поверните телефон. При ширине меньше 600 dp показан один столбец. Начиная с 600 dp справа появляются детали. |
| 3.7–3.8 | `data`, `domain`, `presentation`, `navigation`, `app/src/main/assets/todos.json`, TodoTest и TodoUiTest. |

## Проверка из терминала

Команды выполняются в корне. Для Windows используйте gradlew.bat. Укажите Android SDK через ANDROID_HOME или локальный файл local.properties. Android Studio обычно создаёт этот файл сама.

```sh
./gradlew :app:assembleDebug
./gradlew :app:assembleDebug -PnoName
./gradlew :app:testDebugUnitTest
./gradlew :app:connectedDebugAndroidTest
./gradlew :app:lintDebug
```

Первая и вторая команды пишут в один путь `app/build/outputs/apk/debug/app-debug.apk`. Скопируйте первую сборку перед запуском второй, если нужны оба файла. Обычная версия сначала вызывает Hello с именем, версия с флагом сначала передаёт null. Оба результата можно сравнить на одном экране. У сборок один идентификатор приложения, поэтому при установке одна заменяет другую.

Локальные тесты находятся в `app/src/test`, тесты на устройстве — в `app/src/androidTest`. Для connectedDebugAndroidTest нужен запущенный эмулятор или тестовый телефон. Прошли 8 локальных тестов и 14 тестов на эмуляторе API 35. Android Lint завершился без ошибок. [Отчёт по заданиям и проверкам](REPORT.md).

## Ограничения и оформление

В TodoList JSON задаёт начальные значения. Отметки хранятся в памяти общей ViewModel через репозиторий. После завершения процесса они сбрасываются. Дни в трекере закрываются вручную. Счётчик учебного экрана живёт до удаления его маршрута из стека.

[Палитра Material Theme Builder](https://material-foundation.github.io/material-theme-builder/?primary=%23006B70&colorMatch=false) перенесена в Color.kt. [PT Sans](https://github.com/google/fonts/tree/main/ofl/ptsans) подключён локально. Лицензия находится в `licenses/PT-Sans-OFL.txt`.
