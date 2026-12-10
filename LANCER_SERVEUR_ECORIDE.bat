@echo off
chcp 65001 >nul
title EcoRide API - Serveur Spring Boot (Backend + Frontend)

set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot"
set "MAVEN_HOME=C:\outils\apache-maven-3.9.12"
set "PATH=%JAVA_HOME%\bin;%MAVEN_HOME%\bin;%PATH%"

echo ============================================================
echo   DEMARRAGE DU SERVEUR ECORIDE (SPRING BOOT - PORT 8080)
echo ============================================================
echo   Frontend Web  : http://localhost:8080/
echo   Swagger UI    : http://localhost:8080/swagger-ui/index.html
echo   API REST      : http://localhost:8080/api/vehicules
echo   Identifiants  : ecoride / ecoride2026
echo ============================================================
echo.
echo   Google Chrome va s'ouvrir automatiquement des que le serveur est pret...
echo.

start "" /b powershell -NoProfile -Command "for ($i=0; $i -lt 45; $i++) { Start-Sleep -Seconds 1; try { $r = Invoke-WebRequest -Uri 'http://localhost:8080/' -UseBasicParsing -TimeoutSec 2; if ($r.StatusCode -eq 200) { Start-Process 'C:\Program Files\Google\Chrome\Application\chrome.exe' 'http://localhost:8080/','http://localhost:8080/swagger-ui/index.html'; break } } catch {} }"

cd /d "%~dp001_Projet_Spring_Boot"
call mvn spring-boot:run
pause
