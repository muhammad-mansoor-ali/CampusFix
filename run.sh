#!/bin/sh
# NetBeans ke baghair chalane ke liye (Linux/Mac)
mkdir -p build/classes
javac -d build/classes $(find src -name "*.java") && java -cp build/classes campusfix.main.Main
