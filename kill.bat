@echo off
echo ==================================================
echo      DETENIENDO TODOS LOS SERVICIOS
echo ==================================================
echo.

taskkill /F /IM java.exe

echo.
echo [OK] Servicios detenidos. 
echo      (Puede cerrar esta ventana)
pause
