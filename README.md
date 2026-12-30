# 🏦 FinanceTracker - Трекер личных финансов

<div align="center">
  <h3>Android приложение для управления бюджетом на Kotlin + Jetpack Compose</h3>
  <p>
    <strong>Clean Architecture | MVVM | Room | Hilt | Coroutines</strong>
  </p>
  <p>
    <a href="https://developer.android.com/studio">Android Studio</a> • 
    <a href="https://kotlinlang.org/">Kotlin</a> • 
    <a href="https://firebase.google.com/docs/android/setup">Jetpack Compose</a>
  </p>
</div>

---

## ✨ Особенности

- 📊 **Визуализация бюджета** с графиками
- 💰 **Трекер доходов и расходов**
- 🎯 **Планирование целей**
- 📱 **Clean Architecture** с разделением слоёв
- 🎨 **Jetpack Compose** для современного UI
- 🔒 **Локальное хранение** через Room

---

## 🏗 Архитектура

Проект использует **Clean Architecture** с тремя слоями:

```
┌─────────────────────────────┐
│   PRESENTATION LAYER         │  (UI, ViewModels)
│   • Jetpack Compose screens  │
│   • State management         │
└─────────────────────────────┘
              ↓
┌─────────────────────────────┐
│      DOMAIN LAYER            │  (Business Logic)
│   • Use Cases                │
│   • Entities                 │
└─────────────────────────────┘
              ↓
┌─────────────────────────────┐
│       DATA LAYER             │  (Data Access)
│   • Room Database           │
│   • Repository impl         │
│   • DAO                     │
└─────────────────────────────┘
```

---

## 🛠️ Технологии

| Компонент | Технология | Версия/Примечание |
|-----------|------------|-------------------|
| **Язык** | Kotlin | Современный синтаксис |
| **UI Framework** | Jetpack Compose | Declarative UI |
| **Архитектура** | MVVM + Clean Architecture | Разделение ответственности |
| **ORM** | Room | Локальная база данных |
| **DI** | Hilt | Инжектор от Google |
| **Асинхронность** | Kotlin Coroutines | Асинхронная работа |
| **Минимальная API** | 24 (Android 7.0) | Широкая совместимость |

---

## 📦 Зависимости (Gradle)

```kotlin
// app/build.gradle.kts
dependencies {
    implementation("androidx.core:core-ktx":"1.12.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose":"2.6.2")
    implementation("androidx.activity:activity-compose":"1.8.1")
    
    // Room
    val roomVersion = "2.6.0"
    implementation("androidx.room:room-runtime:$roomVersion")
    kapt("androidx.room:room-compiler:$roomVersion")
    
    // Hilt
    val hiltVersion = "2.48"
    implementation("com.google.dagger:hilt-android:$hiltVersion")
    kapt("com.google.dagger:hilt-compiler:$hiltVersion")
    
    // Coroutines
    val coroutinesVersion = "1.7.3"
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:$coroutinesVersion")
    
    // Compose
    val composeBom = "2023.08.00"
    implementation(platform("androidx.compose:compose-bom:$composeBom"))
}
```

---

## 🚀 Настройка окружения

### Требование: JDK 17

```bash
# JDK 17 установлен в нейтральном пути:
C:\Java\jdk-17.0.21.103-hotspot

# Проверка Java версии:
check_java.cmd
```

### Градуальная версия

```kotlin
// settings.gradle.kts
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "FinanceTracker"
```

---

## 📂 Структура проекта

```
app/
├── src/main/java/com/financetracker/
│   ├── data/
│   │   ├── repository/       # Реализации репозиториев
│   │   ├── dao/              # Data Access Objects
│   │   └── model/            # Entity модели Room
│   ├── domain/
│   │   └── usecase/          # Business Use Cases
│   └── presentation/
│       ├── ui/
│       │   ├── theme/        # Material Theme
│       │   └── screens/      # Compose screens
│       └── viewModel/        # ViewModels
├── build.gradle.kts
└── proguard.txt

gradle/
└── wrapper/
    ├── gradle-wrapper.jar
    ├── gradle-wrapper.properties
    └── gradlew.bat

.build/                    # Gradle build directory (скрытый)
└── caches/

project-level/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties      # JDK и Gradle настройки
└── local.properties       # Путь к Android SDK
```

---

## 📋 Требования для разработки

- **Android Studio** (последняя версия Arctic Fox или новее)
- **JDK 17** (установлен: `C:\Java\jdk-17.0.21.103-hotspot`)
- **Android SDK** (встроен в Android Studio)
- **Git** (для контроля версий)

---

## 🐛 Решение проблем

### Ошибка Gradle Sync

Если видите ошибку:
```
Gradle's dependency cache may be corrupt
```

#### Решение:
1. В Android Studio: `Tools → Gradle → Restart Gradle Daemon`
2. Или через консоль проекта:
   ```cmd
   .\gradlew.bat --stop
   .\gradlew.bat clean --refresh-dependencies
   ```
3. `File → Invalidate Caches / Restart → Invalidate and Restart`

### Ошибка с правами администратора

Из-за кириллицы в имени пользователя (`Банановый Хлеб`) некоторые команды требуют прав администратора. Это нормально - Android Studio работает через обходной путь.

---

## 📖 Дополнительная документация

| Файл | Описание |
|------|----------|
| `PROJECT_STATUS.md` | Подробный статус проекта |
| `GRADLE_SYNC_FIX.md` | Решение проблем Gradle Sync |
| `ENVIRONMENT_SETUP_COMPLETE.md` | Итоги настройки окружения |
| `check_java.cmd` | Скрипт проверки Java установки |

---

## 🎯 Планы разработки

- [ ] Реализовать экраны бюджета
- [ ] Создать модель данных для транзакций
- [ ] Настроить Room базу данных
- [ ] Добавить графики (MPAndroidChart)
- [ ] Настроить Hilt DI
- [ ] Добавить тесты

---

## 📄 Лицензия

Этот проект предназначен для образовательных целей.

---

<div align="center">
  <strong>Удачи в разработке! 🚀</strong>
</div>
