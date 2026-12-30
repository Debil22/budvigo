@echo off
echo ========================================
echo Проверка Java Home для FinanceTracker
echo ========================================
echo.

where java
if %ERRORLEVEL%==0 (
    echo.
    echo Java найден!
    java -version
    
    echo.
    echo Проверяем путь к JAVA_HOME...
    where javahome
    
) else (
    echo.
    echo Внимание: Java не найден в PATH
)

echo.
echo ========================================
echo Проверка завершена
echo ========================================
pause
