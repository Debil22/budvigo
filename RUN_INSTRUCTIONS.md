# 🚀 Запуск FinanceTracker в Android Studio

## ✅ Проверка окружения

### Что должно быть установлено:

- [x] **Android Studio:** `C:\Program Files\Android\Android Studio\bin\studio64.exe`
- [x] **Android SDK:** `C:\Users\Банановый Хлеб\AppData\Local\Android\Sdk`
- [ ] **JDK 17:** Требуется для компиляции проекта

---

## 📦 Установка JDK 17 (Обязательно!)

### Самый простой способ:

1. Скачайте OpenJDK 17 с https://adoptium.net/temurin/releases/?version=17
2. Выберите MSI установщик для Windows
3. Запустите installer и следуйте инструкциям

### Либо используйте встроенную установку Android Studio:

1. Запустите `C:\Program Files\Android\Android Studio\bin\studio64.exe`
2. В первый раз появится окно установки компонентов
3. Поставьте галочки на "JDK" и нажмите "Install and Finish"

---

## 🎯 Открытие проекта в Android Studio

### Пошаговая инструкция:

1. **Запустите Android Studio**
   ```
   C:\Program Files\Android\Android Studio\bin\studio64.exe
   ```

2. **Откройте проект:**
   - Нажмите `File` → `Open...`
   - Найдите папку: `C:\FinanceTracker`
   - Нажмите `OK`

3. **Дождитесь синхронизации:**
   - Android Studio автоматически откроет `settings.gradle.kts`
   - Прокрутите вправо или нажмите `Sync Now` когда появится сообщение о проблемах

4. **Проверьте консоль Gradle:**
   - Window → Tool Windows → Gradle
   - Убедитесь что нет ошибок компиляции

5. **Запустите приложение:**
   - Выберите эмулятор или устройство из выпадающего списка в верхней панели
   - Нажмите зеленую кнопку ▶ (Run)

---

## 🔧 Решение проблем

### Проблема: "Unable to load class 'org.gradle.api.internal.HasConvention'"

**Причина:** Отсутствует JDK или Gradle не может найти Java

**Решение:**
1. Установите JDK 17 (см. раздел выше)
2. Перезапустите Android Studio
3. Сynchronise project ещё раз

### Проблема: Gradle не скачивает зависимости

**Причина:** Нет интернет-соединения или Gradle daemon не работает

**Решение:**
```batch
# Очистите кэш Gradle
rm -rf C:\FinanceTracker\.gradle
rm -rf C:\FinanceTracker\app\.gradle
rm -rf build-cache-*

# В Android Studio: Build → Rebuild Project
```

### Проблема: SDK не найден

**Причина:** Путь к SDK указан неверно в `local.properties`

**Решение:**
- Откройте `C:\FinanceTracker\local.properties`
- Убедитесь что путь правильный:
  ```
  sdk.dir=C:/Users/Банановый Хлеб/AppData/Local/Android/Sdk
  ```

---

## 📋 Чек-лист перед запуском

Проверьте следующее:

- [ ] JDK 17 установлен и работает (`java -version` показывает Java 17)
- [ ] Android Studio открыт и запущен
- [ ] Project Structure → Project → SDK location настроен
- [ ] `local.properties` содержит правильный путь к SDK
- [ ] Нет ошибок в Gradle Console (Window → Tool Windows → Gradle)
- [ ] Эмулятор создан или устройство подключено

---

## 🎮 Управление эмулятором

### Создание эмулятора (если нет):

1. Tools → Device Manager
2. Нажмите `Create Device`
3. Выберите `Phone` → Pick a different API level
4. Скачайте системные образы (Pixel)

### Запуск:

- Выберите устройство из выпадающего списка в верхней панели Android Studio
- Press Run (зеленая кнопка ▶)

---

## 📱 Настройка эмулятора для тестов

Рекомендуемые настройки эмулятора для FinanceTracker:

- **Device:** Pixel 6 or новее
- **API level:** 34 (Android 14)
- **RAM:** минимум 2048 MB
- **Storage:** минимум 2 GB

---

## 🆘 Справочные материалы

| Ресурс | Описание |
|--------|----------|
| [Gradle Documentation](https://docs.gradle.org/) | Документация Gradle |
| [Jetpack Compose Guides](https://developer.android.com/jetpack/compose) | Руководства по Compose |
| [Hilt Guide](https://developer.android.com/training/dependency-injection/hilt-android) | Hilt DI |
| [Room Database](https://developer.android.com/training/data-storage/room) | Room docs |

---

## 📞 Поддержка

Если вы столкнулись с проблемой, проверьте:
1. Android Studio Logcat (View → Tool Windows → Logcat)
2. Gradle Console (Window → Tool Windows → Gradle)
3. Device Logcat (если используете эмулятор)

Для bug reports создайте GitHub Issue с описанием проблемы и скриншотами.
