@echo off
javac ExpenseTracker.java
if errorlevel 1 (
    echo Compilation failed. Check that the JDK is installed.
    pause
    exit /b 1
)
java ExpenseTracker
pause
