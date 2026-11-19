@echo off
setlocal
cd /d "%~dp0"
if exist "runtime\bin\javaw.exe" if exist "StudentProgressTracker.jar" (
  start "Student Progress Tracker" "runtime\bin\javaw.exe" -jar "StudentProgressTracker.jar"
  exit /b 0
)
where javac >nul 2>nul
if errorlevel 1 (
  echo JDK 17 or newer is required. Install a JDK and ensure javac is on PATH.
  pause
  exit /b 1
)
if not exist build mkdir build
dir /s /b src\main\java\*.java > build\sources.txt
javac --release 17 -encoding UTF-8 -d build @build\sources.txt
if errorlevel 1 (
  echo Build failed.
  pause
  exit /b 1
)
java -cp build com.studentprogresstracker.Main
if errorlevel 1 pause
endlocal

