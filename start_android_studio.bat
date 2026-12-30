@echo off
echo Запуск Android Studio...
start "Android Studio" "C:\Program Files\Android\Android Studio\bin\studio64.exe"
echo.
echo Android Studio запущен!
echo.
echo После открытия окна:
echo   1. File -> Open -> Выберите папку C:\FinanceTracker
echo   2. Дождитесь Gradle Sync (нажмите Sync Now если нужно)
echo   3. Проверьте отсутствие ошибок в Gradle Console
echo   4. (Опционально) Tools -> Device Manager -> Create Device
echo   5. Нажмите Run (зелёная кнопка ▶) для запуска приложения
pause
