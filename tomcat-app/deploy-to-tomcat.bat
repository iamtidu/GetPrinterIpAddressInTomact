@echo off
xcopy /E /I /Y WEB-INF C:\apache-tomcat-9.0.113\webapps\PrinterApp\WEB-INF
echo Deployed to Tomcat
pause
