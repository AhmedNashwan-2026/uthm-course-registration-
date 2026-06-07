#!/bin/bash
# run.sh
echo "Compiling Java source files..."
javac src/*.java
if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi
echo "Compilation successful. Running the application..."
java -cp src Main
