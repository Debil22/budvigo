# 🔧 Решение проблемы Gradle Sync

## Ошибка:
```
Unable to find method ''org.gradle.api.artifacts.Dependency org.gradle.api.artifacts.dsl.DependencyHandler.module(java.lang.Object)''
Gradle's dependency cache may be corrupt
```

## Причины:
- Коррумпированный кэш зависимостей Gradle
- Застрявшие процессы Gradle дамонов
- Проблемы с сетевым соединением во время предыдущей синхронизации

## Решение (выполните в Android Studio):

### 1. Остановить Gradle daemons
```
Tools → Gradle → Restart Gradle Daemon
```
**ИЛИ** через консоль Android Studio:
```bash
./gradlew --stop
```
(на Mac/Linux) или
```bash
.\gradlew.bat --stop
```
(на Windows)

### 2. Очистить кэш проекта
В Android Studio:
- File → Invalidate Caches / Restart → **Invalidate and Restart**

ИЛИ через командную строку (в папке проекта):
```cmd
cd C:\FinanceTracker
.\gradlew.bat clean
.\gradlew.bat build --refresh-dependencies
```

### 3. Очистить Gradle кэш вручную (через Android Studio Terminal):
```bash
./gradlew cleanBuildCache
rm -rf ~/.gradle/caches/ (Mac/Linux)
rmdir /S /Q .gradle\caches (Windows - через cmd)
```

### 4. Пересинхронизировать проект:
- File → Sync Project with Gradle Files
**ИЛИ**
- Откройте **Gradle Console** (View → Tool Windows → Gradle) и нажмите **Sync Now**

### 5. Проверить build.gradle.kts файлы на совместимость:

Убедитесь что версии плагинов в `app/build.gradle.kts` и `settings.gradle.kts` совместимы с используемой версией Android Gradle Plugin.

## Альтернативное решение через командную строку:

Если у вас есть права администратора, можно полностью очистить кэш Gradle для проекта:

```cmd
cd C:\FinanceTracker
.\gradlew.bat clean
del /Q /S .gradle\caches 2>nul
rmdir /S /Q .gradle\writable 2>nul
.\gradlew.bat build --refresh-dependencies --no-daemon
```

## Если проблема сохраняется:

1. **Проверьте version каталог Gradle:**
   ```cmd
   type .gradle\version
   ```

2. **Очистите и обновите wrapper:**
   ```cmd
   del .gradlew*
   gradlew.bat wrapper --gradle-version=8.7  # или актуальную версию из проекта
   ```

3. **Проверьте сетевое соединение** - убедитесь что можете открыть maven.google.com в браузере

## Для Android Studio:

После выполнения вышеуказанных шагов:
1. Перезапустите Android Studio (Edit → Preferences/Settings → System → Restart)
2. Откройте Gradle Console (View → Tool Windows → Gradle)
3. Нажмите **Sync Now**

---

**Примечание:** Если проблема связана с конкретным плагином, проверьте `build.gradle.kts` файлы на наличие конфликтов версий или устаревших зависимостей.
