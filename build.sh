#!/bin/bash
echo "Compiling Fractal Tree L-System Generator..."
javac *.java
if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo "Run with: java Main"
else
    echo "Compilation failed!"
    exit 1
fi
