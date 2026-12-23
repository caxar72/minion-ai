@echo off
setlocal
set "VERSION=8.14.3"
set "BASE=%GRADLE_USER_HOME%"
if "%BASE%"=="" set "BASE=%USERPROFILE%\.gradle"
set "BASE=%BASE%\wrapper\dists\blox-arsenal-%VERSION%"
set "GRADLE=%BASE%\gradle-%VERSION%\bin\gradle.bat"
if not exist "%GRADLE%" (
  if not exist "%BASE%" mkdir "%BASE%"
  echo Downloading Gradle %VERSION%...
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$ProgressPreference='SilentlyContinue'; Invoke-WebRequest 'https://services.gradle.org/distributions/gradle-%VERSION%-bin.zip' -OutFile '%BASE%\gradle.zip'; Expand-Archive -LiteralPath '%BASE%\gradle.zip' -DestinationPath '%BASE%' -Force; Remove-Item '%BASE%\gradle.zip'"
  if errorlevel 1 exit /b 1
)
call "%GRADLE%" %*
exit /b %ERRORLEVEL%
