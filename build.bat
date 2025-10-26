@echo off
echo Compiling Fractal Tree L-System Generator...
javac *.java
if %errorlevel% equ 0 (
    echo Compilation successful!
    echo Run with: java Main
) else (
    echo Compilation failed!
    pause
)
