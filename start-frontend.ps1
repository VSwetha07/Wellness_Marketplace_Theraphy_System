# ============================================================
#  start-frontend.ps1  -  Serve frontend (Node.js / Pure PowerShell, NO Python)
# ============================================================

$FRONTEND = "$PSScriptRoot\frontend"
$PORT     = 3000

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "   Therapy System  -  Frontend Startup  " -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Check for Node.js
$nodeCmd = Get-Command node -ErrorAction SilentlyContinue

if ($nodeCmd) {
    try {
        $nodeVer = & node --version
        Write-Host "[OK] Node detected: $nodeVer" -ForegroundColor Green
        Write-Host ""
        Write-Host "[INFO] Serving frontend at http://localhost:$PORT" -ForegroundColor Cyan
        Write-Host "[INFO] Open: http://localhost:$PORT/login.html" -ForegroundColor White
        Write-Host ""
        Write-Host "  Press Ctrl+C to stop the server." -ForegroundColor DarkGray
        Write-Host ""

        # Open browser automatically after 2 seconds
        Start-Job -ScriptBlock {
            Start-Sleep -Seconds 2
            Start-Process "http://localhost:$using:PORT/login.html"
        } | Out-Null

        & node "$FRONTEND\server.js"
        exit 0
    } catch { }
}

# Fallback: Windows PowerShell built-in HTTP listener (Zero dependencies)
Write-Host "[INFO] Using built-in Windows HTTP server on port $PORT" -ForegroundColor Cyan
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
