@echo off
setlocal enabledelayedexpansion

echo ========================================
echo Setup Environment for FinanceTracker
echo ========================================
echo.

REM Находим путь к JDK и устанавливаем в переменные окружения
set "JDK_PATH=C:/Java/jdk-17.0.21.103-hotspot"

REM Проверяем существование директории
if exist "!JDK_PATH!" (
    echo JDK found at: !JDK_PATH!
    
    set "JAVA_HOME=!JDK_PATH!"
    set "Path=%PATH%;!JAVA_HOME!\bin"
    
    echo Java Home set to: %JAVA_HOME%
    echo Path updated successfully
    
    REM Проверка Java
    where java >nul 2>nul
    if %ERRORLEVEL%==0 (
        echo.
        echo SUCCESS! Java is available in PATH
        echo.
        echo JAVA_HOME=%JAVA_HOME%
        java -version
        
    ) else (
        echo.
        echo WARNING: Java not found in PATH despite JAVA_HOME being set
    )
) else (
    echo ERROR: JDK directory not found at !JDK_PATH!
    echo Please check if Microsoft JDK 17 is installed correctly
)

echo.
echo ========================================
echo Environment setup complete
echo ========================================
echo.
pause
