@echo off
setlocal enabledelayedexpansion

echo ========================================
echo Checking Java Installation for FinanceTracker
echo ========================================
echo.

REM Сначала проверяем новый нейтральный путь
set "jdkPath=C:/Java/jdk-17.0.21.103-hotspot"
if exist "!jdkPath!\bin\java.exe" (
    echo ✅ Java found at: !jdkPath!
    "!jdkPath!\bin\java.exe" -version
    echo ========================================
    echo Check complete - SUCCESS!
    echo ========================================
) else (
    echo ⚠️  JDK not found at new location, searching fallback locations...
    echo.
    
    REM Попытка найти папку Microsoft в Program Files или AppData
    set "microsoftDir=C:\Program Files\Microsoft"
    if exist "!microsoftDir!" (
        echo Found Microsoft directory at !microsoftDir!
        dir /b "!microsoftDir!"
        
        set "appdataBase=C:\Users"
        for /f "delims=" %%i in ('dir /b "%appdataBase%\" 2^>nul ^| findstr /i "Банановый") do (
            set "userName=%%i"
            echo Found user: !userName!
            set "userAppData=%appdataBase%\!userName!\AppData\Local\Programs\Microsoft"
            if exist "!userAppData!" (
                echo Found Microsoft in user AppData: !userAppData!
                dir /b "!userAppData!"
                set "jdkDir=!userAppData!\jdk-17.0.21.103-hotspot"
                if exist "!jdkDir!\bin\java.exe" (
                    echo Java found at fallback location: !jdkDir!
                    "!jdkDir!\bin\java.exe" -version
                ) else (
                    echo ⚠️  No jdk-17.0.21.103-hotspot in AppData\Microsoft\!userName!
                )
            ) else (
                echo Directory not found or empty: !userAppData!
            )
        )
    ) else (
        echo ⚠️  Microsoft directory not found at C:\Program Files\Microsoft
        
        set "appdataBase=C:\Users"
        for /f "delims=" %%i in ('dir /b "%appdataBase%\" 2^>nul ^| findstr /i "Банановый") do (
            set "userName=%%i"
            echo Found user: !userName!
            set "userAppData=%appdataBase%\!userName!\AppData\Local\Programs\Microsoft"
            if exist "!userAppData!" (
                echo Found Microsoft in user AppData: !userAppData!
                dir /b "!userAppData!"
                set "jdkDir=!userAppData!\jdk-17.0.21.103-hotspot"
                if exist "!jdkDir!\bin\java.exe" (
                    echo Java found at fallback location: !jdkDir!
                    "!jdkDir!\bin\java.exe" -version
                ) else (
                    echo ⚠️  No jdk-17.0.21.103-hotspot in AppData\Microsoft\!userName!
                )
            ) else (
                echo Directory not found or empty: !userAppData!
            )
        )
    )
)

echo ========================================
echo Check complete
echo ========================================
pause
