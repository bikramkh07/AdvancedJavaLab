#!/bin/bash
echo "Compiling all GUI programs..."
for f in *.java; do
    echo "Compiling $f"
    javac "$f" 2>/dev/null && echo "  OK" || echo "  FAILED"
done
echo "Done! Run any class with: java ClassName"
