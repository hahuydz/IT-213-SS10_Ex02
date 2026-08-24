@echo off
where gradle >nul 2>nul
if %ERRORLEVEL% EQU 0 (
  gradle %*
  exit /b %ERRORLEVEL%
)
echo Gradle Wrapper JAR is not bundled in this training archive. Configure IntelliJ to use a local Gradle installation.
exit /b 1
