@echo off
setlocal
rem Kompilacny skript pre BitLang (Windows CMD / PowerShell)
rem Vyzaduje JDK 21 alebo novsi

if defined JAVA_HOME (
  set "JAVA=%JAVA_HOME%\bin\java.exe"
  set "JAVAC=%JAVA_HOME%\bin\javac.exe"
) else (
  set "JAVA=java"
  set "JAVAC=javac"
)

set "ROOT=%~dp0"
if "%ROOT:~-1%"=="\" set "ROOT=%ROOT:~0,-1%"
set "LIB=%ROOT%\lib"
set "OUT=%ROOT%\lang\bitlang"

if not exist "%OUT%" mkdir "%OUT%"

echo [1/3] Generovanie Java a ANTLR4 suborov pomocou SLANG...
"%JAVA%" -cp "%LIB%\*" slang.Main -d "%OUT%" "%ROOT%\BitLang.txt"
if errorlevel 1 exit /b 1

echo [2/3] Generovanie lexera a parsera pomocou ANTLR4...
"%JAVA%" -cp "%LIB%\antlr4.jar" org.antlr.v4.Tool "%OUT%\BitLang.g4"
if errorlevel 1 exit /b 1

echo [3/3] Kompilacia Java suborov (JDK 21+)...
"%JAVAC%" -cp "%LIB%\antlr4.jar;%ROOT%" "%ROOT%\Main.java" "%ROOT%\BitLangTest.java"
if errorlevel 1 exit /b 1

echo Kompilacia prebehla uspesne.
