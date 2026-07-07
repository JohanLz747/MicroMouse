@echo off
mvn clean package
java -cp target\classes pe.utp.micromouse.app.MicroMouseApp
pause
