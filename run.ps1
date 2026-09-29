# ============================================================
#  run.ps1  -  Run Entire Project Using ONLY Java
# ============================================================

$JAVA = "C:\Program Files\Java\jdk-17\bin\java.exe"
if (-not (Test-Path $JAVA)) {
    $JAVA = "java"
}

$JAR = "$PSScriptRoot\backend\target\therapy-backend-0.0.1-SNAPSHOT.jar"

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "     Therapy System  -  100% Java       " -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

if (-not (Test-Path $JAR)) {
    Write-Host "[INFO] Building Java JAR package..." -ForegroundColor Yellow
    $MVN = "C:\Program Files\apache-maven-3.9.14\bin\mvn.cmd"
    if (Test-Path $MVN) {
        & $MVN -f "$PSScriptRoot\backend\pom.xml" package -DskipTests
    }
}

Write-Host "[INFO] Starting Spring Boot Java server on port 8080..." -ForegroundColor Green
Write-Host "       App URL: http://localhost:8080/login.html" -ForegroundColor Cyan
Write-Host ""

# Open browser automatically once Spring Boot is ready
Start-Job -ScriptBlock {
    $url = "http://localhost:8080/login.html"
    for ($i = 0; $i -lt 45; $i++) {
        Start-Sleep -Seconds 1
        try {
            $resp = Invoke-WebRequest -Uri $url -Method Head -UseBasicParsing -TimeoutSec 1 -ErrorAction SilentlyContinue
            if ($resp.StatusCode -eq 200) {
                break
            }
        } catch { }
    }
    Start-Process $url
} | Out-Null

Write-Host "Opening browser at http://localhost:8080/login.html..." -ForegroundColor Yellow
Write-Host "Press Ctrl+C to stop the Java server." -ForegroundColor DarkGray
Write-Host ""

& $JAVA "-Djavax.net.ssl.trustStoreType=WINDOWS-ROOT" -jar $JAR
