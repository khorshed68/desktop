# ========================================
# My Bank - Run Script for PowerShell
# ========================================

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Starting My Bank Application" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Set paths (UPDATE THESE TO MATCH YOUR SYSTEM)
$JAVAFX_PATH = "C:\javafx-sdk-17\lib"
$SQLITE_JAR = "lib\sqlite-jdbc-3.45.0.0.jar"

# Check if compiled
if (-not (Test-Path "out\com\mybank\Main.class")) {
    Write-Host "[ERROR] Application not compiled!" -ForegroundColor Red
    Write-Host "Please run compile.ps1 first." -ForegroundColor Red
    Write-Host ""
    Read-Host "Press Enter to exit"
    exit 1
}

# Run the application
$runCmd = "java --module-path `"$JAVAFX_PATH`" --add-modules javafx.controls,javafx.fxml -cp `"out;$SQLITE_JAR`" com.mybank.Main"

Invoke-Expression $runCmd

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Application closed" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

Read-Host "Press Enter to exit"
