@echo off
REM ========================================
REM My Bank - Compile Script for Windows
REM ========================================

echo.
echo ========================================
echo My Bank - Compilation Script
echo ========================================
echo.

REM Set paths (UPDATE THESE TO MATCH YOUR SYSTEM)
set JAVAFX_PATH=C:\javafx-sdk-17\lib
set SQLITE_JAR=lib\sqlite-jdbc-3.45.0.0.jar

echo Compiling Java source files...
echo.

REM Compile all Java files
javac --module-path "%JAVAFX_PATH%" ^
      --add-modules javafx.controls,javafx.fxml ^
      -cp "%SQLITE_JAR%" ^
      -d out ^
      src\com\mybank\*.java ^
      src\com\mybank\controllers\*.java ^
      src\com\mybank\database\*.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ERROR] Compilation failed!
    echo Please check the error messages above.
    pause
    exit /b 1
)

echo.
echo Compilation successful!
echo.

echo Creating output directories...
if not exist "out\resources\views" mkdir out\resources\views
if not exist "out\resources\css" mkdir out\resources\css

echo.
echo Copying resources...
xcopy /Y /Q resources\views\* out\resources\views\
xcopy /Y /Q resources\css\* out\resources\css\

echo.
echo ========================================
echo Build completed successfully!
echo ========================================
echo.
echo You can now run the application using run.bat
echo.

pause
