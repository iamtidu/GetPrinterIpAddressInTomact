@echo off
javac -classpath "C:\apache-tomcat-9.0.113\lib\servlet-api.jar" ^
src\PrinterServlet.java -d WEB-INF\classes
echo Build done
pause
