@echo off
setlocal

:: use relative path to lib folder with correct JAR name
set CP=.;lib\mysql-connector-j-9.4.0.jar

echo [INFO] Compiling Java files.....
javac -cp "%CP%" Main.java controller\*.java model\*.java view\*.java util\*.java
if %errorlevel% neq 0 (
	echo X Compilation failed!
	pause
	exit /b
)

echo [INFO] Running MarketingApp...
java -cp "%CP%" Main

endlocal
pause