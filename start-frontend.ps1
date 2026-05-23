# ============================================================
#  start-frontend.ps1  -  Serve the frontend HTML files
# ============================================================

$FRONTEND = "$PSScriptRoot\frontend"
$PORT     = 3000

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "   Therapy System  -  Frontend Startup  " -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Prefer Python HTTP server (usually available)
$pythonCmd = $null
foreach ($cmd in @("python", "python3", "py")) {
    try {
        $ver = & $cmd --version 2>&1
        if ($ver -match "Python") {
            $pythonCmd = $cmd
            Write-Host "[OK] Python detected: $ver" -ForegroundColor Green
            break
        }
    } catch { }
}

if ($pythonCmd) {
    Write-Host ""
    Write-Host "[INFO] Serving frontend at http://localhost:$PORT" -ForegroundColor Cyan
    Write-Host "[INFO] Open your browser and navigate to:" -ForegroundColor DarkGray
    Write-Host "         http://localhost:$PORT/login.html" -ForegroundColor White
    Write-Host ""
    Write-Host "  Press Ctrl+C to stop the server." -ForegroundColor DarkGray
    Write-Host ""

    # Open browser automatically after 2 seconds
    Start-Job -ScriptBlock {
        Start-Sleep -Seconds 2
        Start-Process "http://localhost:$using:PORT/login.html"
    } | Out-Null

    Set-Location $FRONTEND
    & $pythonCmd -m http.server $PORT
    exit 0
}

# Fallback: npx serve
try {
    $nodeVer = & node --version 2>&1
    Write-Host "[OK] Node detected: $nodeVer - using npx serve" -ForegroundColor Green
    Write-Host ""
    Write-Host "[INFO] Serving frontend at http://localhost:$PORT" -ForegroundColor Cyan
    Write-Host "[INFO] Open: http://localhost:$PORT/login.html" -ForegroundColor White
    Write-Host ""

    Start-Job -ScriptBlock {
        Start-Sleep -Seconds 3
        Start-Process "http://localhost:$using:PORT/login.html"
    } | Out-Null

    Set-Location $FRONTEND
    & npx -y serve -l $PORT .
    exit 0
} catch { }

# Last resort: PowerShell built-in HTTP listener
Write-Host "[WARN] Python and Node not found. Using built-in PowerShell HTTP server." -ForegroundColor Yellow
Write-Host ""
Write-Host "[INFO] Serving frontend at http://localhost:$PORT" -ForegroundColor Cyan
Write-Host "[INFO] Open: http://localhost:$PORT/login.html" -ForegroundColor White
Write-Host ""
Write-Host "  Press Ctrl+C to stop the server." -ForegroundColor DarkGray
Write-Host ""

$listener = New-Object System.Net.HttpListener
$listener.Prefixes.Add("http://localhost:$PORT/")
$listener.Start()

# Open browser
Start-Process "http://localhost:$PORT/login.html"

while ($listener.IsListening) {
    $context  = $listener.GetContext()
    $request  = $context.Request
    $response = $context.Response

    $rawUrl   = $request.Url.LocalPath.TrimStart('/')
    if ($rawUrl -eq "") { $rawUrl = "login.html" }

    $filePath = Join-Path $FRONTEND $rawUrl

    if (Test-Path $filePath -PathType Leaf) {
        $content = [System.IO.File]::ReadAllBytes($filePath)
        $ext     = [System.IO.Path]::GetExtension($filePath).ToLower()
        $mime    = switch ($ext) {
            ".html" { "text/html; charset=utf-8" }
            ".css"  { "text/css" }
            ".js"   { "application/javascript" }
            ".png"  { "image/png" }
            ".jpg"  { "image/jpeg" }
            ".ico"  { "image/x-icon" }
            default { "application/octet-stream" }
        }
        $response.ContentType   = $mime
        $response.ContentLength64 = $content.Length
        $response.OutputStream.Write($content, 0, $content.Length)
        Write-Host "  200  GET /$rawUrl" -ForegroundColor Green
    } else {
        $response.StatusCode = 404
        $msg  = [System.Text.Encoding]::UTF8.GetBytes("404 - Not Found: $rawUrl")
        $response.OutputStream.Write($msg, 0, $msg.Length)
        Write-Host "  404  GET /$rawUrl" -ForegroundColor Red
    }

    $response.OutputStream.Close()
}
