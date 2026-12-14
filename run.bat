@echo off
REM NetBeans ke baghair chalane ke liye (Windows)
if not exist build\classes mkdir build\classes
dir /s /b src\*.java > sources.txt
javac -d build\classes @sources.txt
del sources.txt
java -cp build\classes campusfix.main.Main
pause
