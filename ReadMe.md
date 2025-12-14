1. check tomact Version and store it in c folder also check the servalet name in tomcat if get any error and upadte the build-tocat.bat file if got error

2. upadte the nginx.conf [main nginx conf file ]

3. run build-tomcat.bat then deploy-to-tomcat.bat and then run catalina.bat [C:\apache-tomcat-9.0.113\bin] in cmd use "catalina.bat run"

4. run build.bat then run-priner.bat 

5. in cmd run "curl -H "X-Printer-IP: 192.168.100.50" http://localhost/printerapp/print"

    output:- Printer IP logged: 192.168.100.50

    and also check catalina.bat [cmd]
    Client IP  : 127.0.0.1
    Printer IP : 192.168.100.50

    check the log file:
     C:\apache-tomcat-9.0.113\logs in side this "printer-ip.log" this folder
