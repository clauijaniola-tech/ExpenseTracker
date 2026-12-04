
#!/bin/bash

set -e

cd "$(dirname "$0")"

echo "Compiling ExpenseTracker..."

mkdir -p out

javac -d out *.java

echo "Launching ExpenseTracker..."

java -cp out Main
