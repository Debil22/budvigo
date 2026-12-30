@echo off
REM Лаунчер для Android Studio с правильной настройкой JDK

setlocal

echo ========================================
echo FinanceTracker - Android Studio Launcher
echo ========================================
echo.

REM Устанавливаем JAVA_HOME через переменную окружения
REM Используем абсолютный путь в кавычках и прямые слэши
set "JAVA_HOME=C:/Java/jdk-17.0.21.103-hotspot"

echo Setting JAVA_HOME to: %JAVA_HOME%

REM Обновляем PATH, добавляя bin к JDK
set "Path=%PATH%;%JAVA_HOME%\bin"

echo Updated PATH successfully

REM Проверяем Java
where java >nul 2>nul
if %ERRORLEVEL%==0 (
    echo SUCCESS! Java is available.
    
    REM Проверяем версию Java
    echo.
    echo Checking Java version...
    java -version
    
    REM Проверяем путь к Android SDK
    set "ANDROID_HOME=C:/Users/Банановый Хлеб/AppData/Local/Android/Sdk"
    if exist "%ANDROID_HOME%" (
        echo SUCCESS! Android SDK found at: %ANDROID_HOME%
    ) else (
        echo WARNING: Android SDK not found at default location
    )
    
) else (
    echo ERROR: Java not found in PATH despite JAVA_HOME being set.
    echo Please manually configure environment variables or use a different JDK path.
)

echo.
echo ========================================
echo Launching Android Studio...
echo ========================================
echo.

REM Запускаем Android Studio с параметром для открытия проекта
start "" "C:\Program Files\Android\Android Studio\bin\studio64.exe" -fsync "%CD%"

endlocal
