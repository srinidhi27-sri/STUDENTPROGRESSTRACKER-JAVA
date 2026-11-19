@echo off
setlocal
cd /d "%~dp0"
where javac >nul 2>nul
if errorlevel 1 (
  echo JDK 17 or newer is required to build the portable app image.
  pause
  exit /b 1
)
where jpackage >nul 2>nul
if errorlevel 1 (
  echo The JDK jpackage tool is missing. Install a full JDK 17 or newer.
  pause
  exit /b 1
)
if exist build rmdir /s /q build
mkdir build\classes
mkdir build\input
dir /s /b src\main\java\*.java > build\sources.txt
javac --release 17 -encoding UTF-8 -d build\classes @build\sources.txt
if errorlevel 1 (
  echo Build failed.
  pause
  exit /b 1
)
jar --create --file build\input\StudentProgressTracker.jar --main-class com.studentprogresstracker.Main -C build\classes .
if errorlevel 1 (
  echo JAR packaging failed.
  pause
  exit /b 1
)
if not exist dist mkdir dist
jpackage --type app-image --name StudentProgressTracker --app-version 1.0.0 --vendor "Student Progress Tracker" --input build\input --main-jar StudentProgressTracker.jar --dest dist
if errorlevel 1 (
  echo Portable app packaging failed.
  pause
  exit /b 1
)
echo Portable app image created in dist\StudentProgressTracker
endlocal

