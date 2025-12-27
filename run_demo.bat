@echo off
REM Quick launch script for NiftyAPI demo mode
echo ===============================================
echo   Nifty 50 Stock Market API - Demo Mode
echo ===============================================
echo.

cd /d "%~dp0"

REM Compile if needed
if not exist "bin\ApiBase\NiftyAPI.class" (
    echo Compiling NiftyAPI...
    javac -d bin src\ApiBase\NiftyAPI.java
    if errorlevel 1 (
        echo Compilation failed!
        pause
        exit /b 1
    )
    echo Compilation successful!
    echo.
)

REM Run demo mode
echo Running NiftyAPI in demo mode...
echo.
java -cp bin ApiBase.NiftyAPI demo

echo.
echo ===============================================
echo Demo completed successfully!
echo ===============================================
echo.
echo To run with a real API:
echo   run_with_api.bat https://your-api-host.com YOUR_API_KEY
echo.
pause
