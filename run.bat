@echo off
setlocal
rem Spustenie interpretera BitLang (Windows CMD / PowerShell)
rem Pouzitie:
rem   run.bat tests\01_spec_example.bl
rem   "load 13; shl 2; xor 7; not" | .\run.bat

if defined JAVA_HOME (
  set "JAVA=%JAVA_HOME%\bin\java.exe"
) else (
  set "JAVA=java"
)

set "ROOT=%~dp0"
if "%ROOT:~-1%"=="\" set "ROOT=%ROOT:~0,-1%"
"%JAVA%" -cp "%ROOT%;%ROOT%\lib\*" Main %*
