@echo off
REM Script to run NiftyAPI with real API credentials
echo ===============================================
echo   Nifty 50 Stock Market API - Real Mode
echo ===============================================
echo.

if "%~1"=="" (
    echo ERROR: Base URL is required!
    echo.
    echo Usage: run_with_api.bat BASE_URL [API_KEY]
    echo Example: run_with_api.bat https://www.nseindia.com/api mykey123
    echo.
    echo Or set environment variables:
    echo   set NIFTY_API_BASE_URL=https://www.nseindia.com/api
    echo   set NIFTY_API_KEY=mykey123
    echo   run_with_api.bat
    echo.
    pause
    exit /b 1
)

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

REM Run with provided credentials
echo Running NiftyAPI with real API...
echo Base URL: %~1
echo.
java -cp bin ApiBase.NiftyAPI %*

echo.
pause
