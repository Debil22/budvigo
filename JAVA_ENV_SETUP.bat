@echo off
REM Скрипт для настройки Java окружения в FinanceTracker project

echo ============================================
echo  Настройка JDK 17 для FinanceTracker
echo ============================================
echo.

REM Путь к JDK
set JAVA_HOME=C:/Java/jdk-17.0.21.103-hotspot

echo Проверка установки JDK...
if exist "%JAVA_HOME%\bin\java.exe" (
    echo ✅ Java найден в: %JAVA_HOME%
    
    echo Проверяем версию Java...
    java -version
    
    echo.
    echo ============================================
    echo  Добавляем Java в системные переменные PATH
    echo ============================================
    echo.
    
    REM Добавляем JAVA_HOME в начало PATH
    for /f "delims=" %i in ('echo.%path%') do set OLD_PATH=%i
    
    echo Установка JAVA_HOME и добавление в PATH...
    echo Если вы хотите сделать это навсегда, выполните команду:
    echo 
    echo   setx JAVA_HOME "%JAVA_HOME%" /M
    echo   for %%i in (PATH) do (set "%%i=;%JAVA_HOME%\bin;%%i") /M
    
    echo.
    echo Теперь вы можете проверить Java командой:
    echo java -version
    echo javac -version
) else (
    echo ❌ JDK не найден! Проверьте установку:
    echo %JAVA_HOME%
    echo.
)

echo.
echo Если скрипт запущен в Android Studio, он будет автоматически использовать JAVA_HOME из проекта.
echo Для компиляции в IDE добавьте %JAVA_HOME%\bin в переменную PATH системы или настройте Gradle settings.

echo.
pause
