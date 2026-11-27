# =========================================================================
# SmartCity360 - PowerShell Build & Packaging Script
# JIAT Object Oriented Design Patterns II Final Assessment
# =========================================================================

Write-Host "=========================================================" -ForegroundColor Cyan
Write-Host " SmartCity360: Automated Build & Packaging Pipeline" -ForegroundColor Cyan
Write-Host "=========================================================" -ForegroundColor Cyan

# Step 1: Clean & Compile
Write-Host "`n[1/3] Compiling Project with Apache Maven..." -ForegroundColor Yellow
mvn clean compile
if ($LASTEXITCODE -ne 0) {
    Write-Error "Maven compilation failed."
    exit $LASTEXITCODE
}

# Step 2: Test Suite
Write-Host "`n[2/3] Executing JUnit 5 Design Pattern Tests..." -ForegroundColor Yellow
mvn test
if ($LASTEXITCODE -ne 0) {
    Write-Error "JUnit test suite execution failed."
    exit $LASTEXITCODE
}

# Step 3: Package WAR
Write-Host "`n[3/3] Generating Jakarta EE 10 WAR Package..." -ForegroundColor Yellow
mvn package -DskipTests
if ($LASTEXITCODE -ne 0) {
    Write-Error "Maven WAR packaging failed."
    exit $LASTEXITCODE
}

# Step 4: Zip Archive
Write-Host "`nGenerating SmartCity360_OODP_II_Project.zip..." -ForegroundColor Green
$zipItems = @(
    "pom.xml",
    "src",
    "docs",
    "README.md",
    "ACADEMIC_PROJECT_REPORT.md",
    "ACADEMIC_PROJECT_REPORT.html",
    "SmartCity360_Academic_Report.pdf",
    "VIVA_PRESENTATION_AND_VIDEO_SCRIPT.md",
    "build-and-package.bat",
    "build-and-package.ps1"
)

Compress-Archive -Path $zipItems -DestinationPath "SmartCity360_OODP_II_Project.zip" -Force
Write-Host "`n[SUCCESS] Project archive ready: SmartCity360_OODP_II_Project.zip" -ForegroundColor Green
Write-Host "[SUCCESS] Deployable WAR ready: target/SmartCity360.war" -ForegroundColor Green
