# Установка JDK 17 для FinanceTracker

## Текущая ситуация

✅ **Android Studio:** `C:\Program Files\Android\Android Studio\bin\studio64.exe`  
✅ **Android SDK:** `C:\Users\Банановый Хлеб\AppData\Local\Android\Sdk` (установлен)  
⚠️ **JDK 17:** Требуется для компиляции проекта

## Способ 1: Установить через Android Studio (Рекомендуется)

1. Запустите Android Studio по пути выше
2. При первом запуске появится окно установки компонентов
3. Поставьте галочки на "Android SDK" и "JDK"
4. Нажмите "Install and Finish"

## Способ 2: Скачать JDK вручную

### Вариант А: OpenJDK 17 (Бесплатно, рекомендуется)

1. Перейдите на: https://adoptium.net/temurin/releases/?version=17
2. Скачайте MSI установщик для Windows
3. Запустите файл и следуйте инструкциям установки

### Вариант Б: Oracle JDK 17 (Платный для коммерческого использования)

Скачайте с: https://www.oracle.com/java/technologies/downloads/#jdk17-windows

## После установки JDK

1. Откройте Android Studio
2. Синхронизируйте проект с Gradle
3. Запустите на эмуляторе или устройстве

## Проверка установки

Откройте командную строку и введите:
```batch
java -version
javac -version
```

Долно показаться: `openjdk version "17.x.x"`
