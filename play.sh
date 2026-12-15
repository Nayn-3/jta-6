#!/bin/bash
cd "$(dirname "$0")"
rm -rf jta/out
javac -encoding UTF-8 -d jta/out $(find jta/src -name '*.java')
java -Dstdout.encoding=UTF-8 -cp jta/out Main
