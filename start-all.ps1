# ============================================================
#  start-all.ps1  -  Launch BOTH backend and frontend
# ============================================================

$ROOT = $PSScriptRoot

Write-Host ""
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "      Therapy System  -  Full Startup     " -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "  Starting Backend  (Spring Boot  -> port 8080)" -ForegroundColor Yellow
Write-Host "  Starting Frontend (Static Server -> port 3000)" -ForegroundColor Yellow
Write-Host ""

# Launch backend in a new window
Start-Process powershell.exe -ArgumentList `
    "-NoExit", "-ExecutionPolicy", "Bypass", "-File", "`"$ROOT\start-backend.ps1`"" `
    -WindowStyle Normal

Start-Sleep -Seconds 1

# Launch frontend in a new window
Start-Process powershell.exe -ArgumentList `
    "-NoExit", "-ExecutionPolicy", "Bypass", "-File", "`"$ROOT\start-frontend.ps1`"" `
    -WindowStyle Normal

Write-Host "  Two terminal windows have been opened." -ForegroundColor Green
Write-Host ""
Write-Host "  -------------------------------------------" -ForegroundColor DarkGray
Write-Host "    Backend  API : http://localhost:8080/api " -ForegroundColor White
Write-Host "    Frontend App : http://localhost:3000     " -ForegroundColor White
Write-Host "    Login Page   : http://localhost:3000/    " -ForegroundColor White
Write-Host "                   login.html                " -ForegroundColor White
Write-Host "  -------------------------------------------" -ForegroundColor DarkGray
Write-Host ""
Write-Host "  NOTE: The backend may take 20-30 seconds to start." -ForegroundColor DarkYellow
Write-Host "        MongoDB must be running on localhost:27017."   -ForegroundColor DarkYellow
Write-Host ""
