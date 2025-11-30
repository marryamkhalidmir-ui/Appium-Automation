@echo off
echo ========================================
echo Setting up Java and Maven Environment
echo ========================================

set JAVA_HOME=C:\Program Files\Java\jdk-25
set PATH=%JAVA_HOME%\bin;C:\apache-maven-3.9.6\bin;%PATH%

echo.
echo Java Version:
java -version
echo.
echo Maven Version:
mvn --version
echo.

echo ========================================
echo Compiling Project
echo ========================================
cd /d D:\appium-mobile-automation
mvn clean compile -e

echo.
echo ========================================
echo Compilation Complete!
echo ========================================
pause

