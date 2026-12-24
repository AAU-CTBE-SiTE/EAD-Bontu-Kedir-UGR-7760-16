@echo off
echo === Java (need 17 or newer) ===
java -version
echo JAVA_HOME=%JAVA_HOME%
echo === Git ===
git --version
echo === MySQL service ===
sc query state= all | findstr /i "mysql"
echo === Ollama ===
ollama --version
ollama list
echo === Ports already in use (ideally nothing below) ===
netstat -ano | findstr "LISTENING" | findstr ":8080 :8081 :8082 :8083 :8084 :8761 :8888"
pause
