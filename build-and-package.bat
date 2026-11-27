@echo off
REM =========================================================================
REM SmartCity360 - Automated Build & Packaging Script
REM JIAT Object Oriented Design Patterns II Final Assessment
REM =========================================================================

echo [1/3] Cleaning and compiling with Maven...
call mvn clean compile
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Maven compilation failed. Please fix compilation errors.
    pause
    exit /b %ERRORLEVEL%
)

echo [2/3] Running JUnit 5 Design Pattern Test Suite...
call mvn test
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Unit tests failed.
    pause
    exit /b %ERRORLEVEL%
)

echo [3/3] Packaging WAR file...
call mvn package -DskipTests
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] WAR packaging failed.
    pause
    exit /b %ERRORLEVEL%
)

echo.
echo Packaging SmartCity360_OODP_II_Project.zip...
powershell -Command "Compress-Archive -Path pom.xml, src, docs, README.md, ACADEMIC_PROJECT_REPORT.md, ACADEMIC_PROJECT_REPORT.html, SmartCity360_Academic_Report.pdf, VIVA_PRESENTATION_AND_VIDEO_SCRIPT.md, build-and-package.bat, build-and-package.ps1 -DestinationPath SmartCity360_OODP_II_Project.zip -Force"

if exist SmartCity360_OODP_II_Project.zip (
    echo [SUCCESS] Build and packaging complete!
    echo Deliverable Archive: SmartCity360_OODP_II_Project.zip
    echo Target WAR: target\SmartCity360.war
) else (
    echo [WARNING] Could not create zip automatically with PowerShell. You can run ProjectPackager.java in your IDE.
)

pause
