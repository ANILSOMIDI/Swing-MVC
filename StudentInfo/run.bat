@echo off
setlocal

:: Set classpath
set CLASSPATH=.;lib\mysql-connector-j-9.4.0.jar;bin

:: Compile all Java files
javac -d bin -cp lib\mysql-connector-j-9.4.0.jar model\StudentDetails.java dao\StudentDAO.java ui\StudentApp.java

:: Run the main class
java -cp %CLASSPATH% ui.StudentApp

pause