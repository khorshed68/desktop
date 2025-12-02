# ========================================
# My Bank - Compile Script for PowerShell
# ========================================

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "My Bank - Compilation Script" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Set paths (UPDATE THESE TO MATCH YOUR SYSTEM)
$JAVAFX_PATH = "C:\javafx-sdk-17\lib"
$SQLITE_JAR = "lib\sqlite-jdbc-3.45.0.0.jar"

Write-Host "Compiling Java source files..." -ForegroundColor Yellow
Write-Host ""

# Compile all Java files
$compileCmd = "javac --module-path `"$JAVAFX_PATH`" --add-modules javafx.controls,javafx.fxml -cp `"$SQLITE_JAR`" -d out src\com\mybank\*.java src\com\mybank\controllers\*.java src\com\mybank\database\*.java"

Invoke-Expression $compileCmd

if ($LASTEXITCODE -ne 0) {
    Write-Host ""
    Write-Host "[ERROR] Compilation failed!" -ForegroundColor Red
    Write-Host "Please check the error messages above." -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host ""
Write-Host "Compilation successful!" -ForegroundColor Green
Write-Host ""

Write-Host "Creating output directories..." -ForegroundColor Yellow
New-Item -Path "out\resources\views" -ItemType Directory -Force | Out-Null
New-Item -Path "out\resources\css" -ItemType Directory -Force | Out-Null

Write-Host ""
Write-Host "Copying resources..." -ForegroundColor Yellow
Copy-Item -Path "resources\views\*" -Destination "out\resources\views\" -Force
Copy-Item -Path "resources\css\*" -Destination "out\resources\css\" -Force

Write-Host ""
Write-Host "========================================" -ForegroundColor Green
Write-Host "Build completed successfully!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Write-Host ""
Write-Host "You can now run the application using run.ps1" -ForegroundColor Cyan
Write-Host ""

Read-Host "Press Enter to exit"
