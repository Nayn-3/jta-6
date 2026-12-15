#!/bin/bash
javac -encoding UTF-8 -d jta/out jta/src/*.java
java -Dstdout.encoding=UTF-8 -cp jta/out Main
