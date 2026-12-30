# Budvigo

**Budvigo** — Android-приложение для учёта личных финансов: баланс, доходы и расходы, последние операции и счета. Данные хранятся локально в Room.

![Главный экран Budvigo](docs/screenshots/home.png)

## Возможности

- общий баланс, суммарные доходы и расходы;
- список последних операций;
- добавление доходов и расходов с категорией и привязкой к типу счёта;
- экран счетов: список, суммарный баланс и удаление счёта;
- добавление счетов: сбережения, криптовалюта, акции, наличные;
- локальное хранение без сети и аккаунта.

## Стек

| Компонент | Технология |
| --- | --- |
| Язык | Kotlin 1.9.20 |
| UI | Jetpack Compose (BOM 2024.02.00), Material 3 |
| Навигация | Navigation Compose 2.7.6 |
| Архитектура | MVVM, Clean Architecture-подобное разделение слоёв |
| DI | Hilt 2.49 (KSP) |
| Хранилище | Room 2.6.1 (KSP) |
| Асинхронность | Kotlin Coroutines 1.7.3 |
| Сборка | Gradle 8.7, Android Gradle Plugin 8.1.2 |
| Android SDK | minSdk 24, compileSdk/targetSdk 34 |

## Требования

- JDK 17;
- Android SDK: `platforms;android-34`, `build-tools;34.0.0`, `platform-tools`;
- для установки на устройство — ADB и включённая USB-отладка.

## Сборка

Укажите JDK 17 и путь к Android SDK. Файл `local.properties` не коммитится.

```bash
export JAVA_HOME=/path/to/jdk-17
export ANDROID_HOME=/path/to/android-sdk
export PATH="$JAVA_HOME/bin:$ANDROID_HOME/platform-tools:$PATH"
printf 'sdk.dir=%s\n' "$ANDROID_HOME" > local.properties

./gradlew assembleDebug
./gradlew assembleRelease
```

Готовые APK:

- `app/build/outputs/apk/debug/app-debug.apk`
- `app/build/outputs/apk/release/app-release.apk`

### Подпись release-сборки

Release подписывается, если в корне проекта есть **неотслеживаемый git** файл `keystore.properties`:

```properties
storeFile=/absolute/path/to/budvigo-release.jks
storePassword=change-me
keyAlias=budvigo
keyPassword=change-me
```

`storeFile` может быть абсолютным путём или путём относительно `app`. Без `keystore.properties` команда `assembleRelease` создаёт неподписанный APK. Keystore и пароли в репозиторий не добавляются.

Debug- и release-сборки имеют одинаковый `applicationId` (`com.budvigo.app`) и разные ключи подписи, поэтому перед переключением между ними приложение нужно удалить с устройства.

### Установка на устройство

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
# или
adb install -r app/build/outputs/apk/release/app-release.apk
adb shell am start -n com.budvigo.app/.MainActivity
```

## Тесты

```bash
./gradlew testDebugUnitTest
```

JUnit-тесты покрывают `FinanceViewModel` (баланс, доходы, расходы, добавление, удаление и обновление операций) и `AccountViewModel` (загрузка счетов, суммарный баланс, добавление, изменение и удаление счёта).

## Скриншоты

| Счета | Новая операция | Новый счёт |
| --- | --- | --- |
| [accounts.png](docs/screenshots/accounts.png) | [add-transaction.png](docs/screenshots/add-transaction.png) | [add-account.png](docs/screenshots/add-account.png) |

Скриншоты сделаны на реальном устройстве Samsung SM-A510F (LineageOS 17.1, Android 10).

## Структура проекта

```text
.
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/budvigo/app/
│       │   ├── MainActivity.kt
│       │   ├── MainApplication.kt
│       │   ├── data/          # Room: entity, DAO, repository, mapper
│       │   ├── di/            # Hilt-модуль
│       │   ├── domain/        # модели и контракты репозиториев
│       │   └── ui/            # Compose-экраны и ViewModel
│       └── res/
├── app/src/test/              # JUnit-тесты ViewModel
├── docs/screenshots/
├── gradle/wrapper/
├── build.gradle.kts
├── settings.gradle.kts
└── gradlew
```

## Ограничения текущей версии

- это компактный MVP: редактирование и удаление операций из UI пока не реализовано;
- счета можно добавлять, просматривать и удалять, но редактирование счёта из UI пока не реализовано.

## Лицензия

[MIT](LICENSE)
