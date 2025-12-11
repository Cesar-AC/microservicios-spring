@echo off
cls
echo ==================================================
echo      INICIANDO SISTEMA DE E-COMMERCE (CESAR AC)
echo ==================================================
echo.

echo [0/5] Deteniendo procesos Java antiguos...
taskkill /F /IM java.exe >nul 2>&1
timeout /t 2 /nobreak >nul

echo.
echo [1/5] Iniciando Discovery Server (Eureka)...
start "Discovery Server (8761)" cmd /c "cd discovery-server && mvn spring-boot:run -DskipTests"
echo    ... Esperando 15 segundos ...
timeout /t 15 /nobreak >nul

echo.
echo [2/5] Iniciando Product Service (8081)...
start "Product Service (8081)" cmd /c "cd product-service && mvn spring-boot:run -DskipTests"

echo [3/5] Iniciando User Service (8082)...
start "User Service (8082)" cmd /c "cd user-service && mvn spring-boot:run -DskipTests"

echo [4/5] Iniciando Order Service (8083)...
start "Order Service (8083)" cmd /c "cd order-service && mvn spring-boot:run -DskipTests"

echo    ... Esperando 10 segundos ...
timeout /t 10 /nobreak >nul

echo.
echo [5/5] Iniciando API Gateway (8080)...
start "API Gateway (8080)" cmd /c "cd api-gateway && mvn spring-boot:run -DskipTests"

echo.
echo ==================================================
echo      SISTEMA INICIADO EXITOSAMENTE
echo ==================================================
echo.
echo Discovery: http://localhost:8761
echo Gateway:   http://localhost:8080
echo Frontend:  Abriendo navegador...
echo.

timeout /t 5 /nobreak >nul
start frontend\index.html

echo Para detener todo, ejecuta: kill.bat
pause
