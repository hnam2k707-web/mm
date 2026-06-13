@echo off
chcp 65001 > nul
javac -encoding UTF-8 -d out src/main/java/com/example/studentmanagement\*.java
if errorlevel 1 (
  echo Compile failed.
  pause
  exit /b 1
)
java -cp out com.example.studentmanagement.Main
