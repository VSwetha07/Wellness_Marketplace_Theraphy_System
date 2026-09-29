# ============================================================
#  start-backend.ps1  –  Build & run the Spring Boot backend
# ============================================================

$MAVEN_HOME = "C:\Program Files\apache-maven-3.9.14"
$MVN        = "$MAVEN_HOME\bin\mvn.cmd"
$BACKEND    = "$PSScriptRoot\backend"

Write-Host ""
Write-Host "=======================================" -ForegroundColor Cyan
Write-Host "   Therapy System  –  Backend Startup  " -ForegroundColor Cyan
Write-Host "=======================================" -ForegroundColor Cyan
Write-Host ""

# ── Verify Maven ─────────────────────────────────────────────
if (-not (Test-Path $MVN)) {
    Write-Host "[ERROR] Maven not found at: $MVN" -ForegroundColor Red
    Write-Host "Please install Apache Maven or update the MAVEN_HOME path in this script." -ForegroundColor Yellow
    Read-Host "Press Enter to exit"
    exit 1
}

# ── Verify Java ──────────────────────────────────────────────
try {
    $javaVer = & java -version 2>&1 | Select-String "version"
    Write-Host "[OK] Java detected: $javaVer" -ForegroundColor Green
} catch {
    Write-Host "[ERROR] Java not found. Please install Java 17." -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host ""
Write-Host "[INFO] Maven : $MVN" -ForegroundColor DarkGray
Write-Host "[INFO] Project: $BACKEND" -ForegroundColor DarkGray
Write-Host ""

# ── Build & Run ──────────────────────────────────────────────
Set-Location $BACKEND

$env:MAVEN_OPTS = "-Djavax.net.ssl.trustStoreType=WINDOWS-ROOT"

Write-Host "[STEP 1/2] Building project with Maven..." -ForegroundColor Yellow
& $MVN clean package -DskipTests
if ($LASTEXITCODE -ne 0) {
    Write-Host ""
    Write-Host "[ERROR] Maven build failed. Fix the errors above and try again." -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host ""
Write-Host "[STEP 2/2] Starting Spring Boot application on http://localhost:8080 ..." -ForegroundColor Yellow
Write-Host ""
Write-Host "  API Base URL : http://localhost:8080/api" -ForegroundColor Cyan
Write-Host "  SQL Database : Persistent H2 SQL (data/therapydb)" -ForegroundColor Cyan
Write-Host "  SQL Console  : http://localhost:8080/h2-console" -ForegroundColor Cyan
Write-Host ""
Write-Host "  Press Ctrl+C to stop the server." -ForegroundColor DarkGray
Write-Host ""

& $MVN spring-boot:run
