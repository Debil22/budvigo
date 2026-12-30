# FinanceTracker - Полная структура проекта

## Архитектура
- **MVVM** с принципами Clean Architecture
- **Domain Layer**: бизнес-логика, модели данных
- **Data Layer**: Room DB, Hilt DI, реализации репозиториев
- **UI Layer**: Jetpack Compose экраны

## Структура папок

### app/src/main/java/com/financetracker/

#### MainActivity.kt
Главный entry point с навигацией между экранами.

### ui/
├── screens/                    # Compose экраны
│   ├── FinanceHomeScreen.kt    # Главный экран с балансом и навигацией
│   ├── TransactionFormScreen.kt# Форма добавления транзакций
│   └── AccountFormScreen.kt    # Управление счетами

### domain/
├── model/                      # Domain модели (абстрактные)
│   ├── Transaction.kt          # Модель транзакции
│   ├── Account.kt              # Модель счёта
│   └── Category.kt             # Категории

└── repository/                 # Интерфейсы репозиториев
    ├── TransactionRepository.kt
    └── AccountRepository.kt

### data/
├── entity/                     # Room Entity (для миграции)
│   ├── TransactionEntity.kt
│   └── AccountEntity.kt

├── dao/                        # Data Access Object
│   ├── TransactionDao.kt       # DAO для транзакций
│   └── AccountDao.kt           # DAO для счетов

├── mapper/                     # Мappers между слоями (Room <-> Domain)
│   └── TransactionMapper.kt    # Конвертация Entity <-> Model

├── repository/                 # Реализации репозиториев
│   ├── TransactionRepositoryImpl.kt
│   └── AccountRepositoryImpl.kt

├── Database.kt                 # Room DB schema
└── LocalDatabaseAccessor.kt    # Singleton accessor (Hilt + Room)

### di/
├── BindingModule.kt            # Hilt DI для DAO и Repository
├── AppModule.kt                # DI модуль приложения
└── MainApplication.kt          # Application + Hilt setup

## Работа с базой данных

### Database schema (v2 в Database.kt)
- **Transactions** таблица: id, description, amount, type, date, categoryId, accountType
- **Accounts** таблица (при необходимости): id, name, type, balance

### TypeConverter для Room
Можно добавить конвертацию между доменными моделями и Room Entity через `@TypeConverter`.

## Навигация

Основная навигация реализована через back stack в MainActivity:
- Главный экран → Добавить транзакцию (back возвращает)
- Добавление счёта тоже возвращается обратно

Для более сложной навигации можно добавить Navigation Compose.

## Запуск

### Requirements:
- Android Studio Arctic Fox или новее
- JDK 17
- Android Device Manager или эмулятор

### Quick start:
```powershell
cd C:\FinanceTracker
gradlew.bat assembleDebug
# APK в: app\build\outputs\apk\debug\app-debug.apk
```

## Планы на развитие

- [ ] Графики расходов (MPAndroidChart)
- [ ] Экспорт/импорт CSV
- [ ] Уведомления о балансе
- [ ] Мультивалютная поддержка
- [ ] Интеграция с Google Fit для активности
