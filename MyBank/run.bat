@echo off
REM ========================================
REM My Bank - Run Script for Windows
REM ========================================

echo.
echo ========================================
echo Starting My Bank Application
echo ========================================
echo.

REM Set paths (UPDATE THESE TO MATCH YOUR SYSTEM)
set JAVAFX_PATH=C:\javafx-sdk-17\lib
set SQLITE_JAR=lib\sqlite-jdbc-3.45.0.0.jar

REM Check if compiled
if not exist "out\com\mybank\Main.class" (
    echo [ERROR] Application not compiled!
    echo Please run compile.bat first.
    echo.
    pause
    exit /b 1
)

REM Run the application
java --module-path "%JAVAFX_PATH%" ^
     --add-modules javafx.controls,javafx.fxml ^
     -cp "out;%SQLITE_JAR%" ^
     com.mybank.Main

echo.
echo ========================================
echo Application closed
echo ========================================
echo.

pause
