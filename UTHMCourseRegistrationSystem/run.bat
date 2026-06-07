@echo off
REM run.bat
echo Compiling Java source files...
javac src/*.java
if %ERRORLEVEL% NEQ 0 (
    echo Compilation failed!
    pause
    exit /b %ERRORLEVEL%
)
echo Compilation successful. Running the application...
java -cp src Main
pause
