@echo off
setlocal
rem Spustenie automatizovanej testovacej sady BitLangTest (Windows)

if defined JAVA_HOME (
  set "JAVA=%JAVA_HOME%\bin\java.exe"
) else (
  set "JAVA=java"
)

set "ROOT=%~dp0"
if "%ROOT:~-1%"=="\" set "ROOT=%ROOT:~0,-1%"
"%JAVA%" -cp "%ROOT%;%ROOT%\lib\*" BitLangTest
