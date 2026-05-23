# Therapy System — Running Guide

## Prerequisites

| Tool | Version | Status |
|------|---------|--------|
| Java JDK | 17 | ✅ Installed |
| Apache Maven | 3.9.14 | ✅ Installed at `C:\Program Files\apache-maven-3.9.14` |
| MongoDB | Any | ✅ Running as Windows Service on port 27017 |

---

## Quick Start (Recommended)

Right-click `start-all.ps1` → **Run with PowerShell**

This opens **two terminal windows** automatically:
- One for the **Backend** (Spring Boot on port 8080)
- One for the **Frontend** (Static server on port 3000)

Then open your browser at: **http://localhost:3000/login.html**

---

## Start Individually

### Backend only
```powershell
# Right-click → Run with PowerShell
.\start-backend.ps1
```
Backend API available at: `http://localhost:8080/api`

### Frontend only
```powershell
# Right-click → Run with PowerShell
.\start-frontend.ps1
```
Frontend available at: `http://localhost:3000/login.html`

---

## Project Structure

```
Therapy System/
├── backend/                   ← Spring Boot (Java 17 + MongoDB)
│   ├── pom.xml
│   └── src/main/java/com/wellness/therapy/
│       ├── TherapyApplication.java
│       ├── config/CorsConfig.java
│       ├── controller/AuthController.java
│       ├── model/  (User, Booking, Order, Profile, ...)
│       └── repository/
├── frontend/                  ← Static HTML pages
│   ├── login.html             ← Entry point
│   ├── Dashboard.html
│   ├── profile.html
│   └── ... (16 more pages)
├── start-backend.ps1          ← Starts Spring Boot
├── start-frontend.ps1         ← Starts static file server
└── start-all.ps1              ← Starts BOTH (use this)
```

---

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| POST | `/api/auth/login` | Login with email + password |

---

## Troubleshooting

### Backend won't start
- Ensure MongoDB service is running: open **Services** → find **MongoDB** → Start
- Check `backend/src/main/resources/application.properties` — MongoDB URI must match

### Maven not found
- The scripts use the full path `C:\Program Files\apache-maven-3.9.14\bin\mvn.cmd`
- If you moved Maven, update the `$MAVEN_HOME` line at the top of `start-backend.ps1`

### PowerShell execution policy error
Run this once in an Admin PowerShell:
```powershell
Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser
```

### Frontend shows blank page or 404
- Make sure you opened `http://localhost:3000/login.html` (not just port 3000)
- Or open the HTML files directly in your browser from the `frontend/` folder
