# Student Progress Tracker

A polished Java Swing desktop app for managing students, attendance, coursework and academic progress. No third-party runtime dependencies are used. When packaged with `Build-Portable.bat` on Windows, `jpackage` bundles a Java runtime into the app image so recipients do not need to install Java.

## Launch

For everyday use, build the portable app image on Windows using `Build-Portable.bat`, then distribute the generated `dist\StudentProgressTracker` folder. Double-click `StudentProgressTracker.exe` from that folder. Keep the full folder together when moving or copying it. No administrator access or internet connection is needed to launch the built app image.

For source users with JDK 17+, `Launch.bat` compiles and runs the project directly. `Build-Portable.bat` builds the self-contained app image with the installed JDK's `jpackage` tool.

Each Windows account keeps its own records in `%LOCALAPPDATA%\StudentProgressTracker\students.dat`. The first run seeds eight sample students. Copy that file separately if you want to migrate a user's records to another PC; the app image itself contains no machine-specific records.

## Features

- Blush and beige dashboard with live summary cards and a custom grade distribution chart.
- Student create, edit, delete and search.
- Attendance marking per date, including present, absent, late and excused.
- Assignment, examination and project scores with configurable weighted overall score, letter grade and status.
- Student progress report with attendance, assessment history and export to CSV or TXT.
- Insight Lab with score momentum, class assessment coverage, and early-support flags for low averages and recent absences.
- Whole-class CSV export.
- Atomic local file persistence; no database server or external libraries required.
- OOP model uses an abstract `Person`, concrete `Student`, assessment/attendance value models, a repository abstraction and a file-backed implementation.

## Scoring

Default weights are Assignments 30%, Examinations 50%, Projects 20%. Each category is averaged independently; a category without scores is omitted and the remaining weights are normalized. Grade bands: A ≥ 90, B ≥ 80, C ≥ 70, D ≥ 60, otherwise F. Status is On Track (≥75), Needs Support (≥60), or At Risk (<60).

## Project layout

`src/main/java/com/studentprogresstracker/` contains `model`, `repository`, `service`, `ui` and `util` packages. Persistent records are stored in the current user's local app data; exports are written to a location selected by the user.

## Build

Run `Launch.bat`. It uses only `javac` and `java` from the installed JDK and is compatible with JDK 17+.

