@echo off
cd /d "%~dp0"
if "%ENCRYPT_KEY%"=="" (echo Set ENCRYPT_KEY first, see README & pause & exit /b 1)
start "config-server" cmd /k java -jar config-server\target\config-server.jar
timeout /t 20
start "eureka-server" cmd /k java -jar eureka-server\target\eureka-server.jar
timeout /t 20
start "customer-service" cmd /k java -jar customer-service\target\customer-service.jar
start "order-service" cmd /k java -jar order-service\target\order-service.jar
start "product-service" cmd /k java -jar product-service\target\product-service.jar
start "ai-qa-service" cmd /k java -jar ai-qa-service\target\ai-qa-service.jar
timeout /t 20
start "api-gateway" cmd /k java -jar api-gateway\target\api-gateway.jar
