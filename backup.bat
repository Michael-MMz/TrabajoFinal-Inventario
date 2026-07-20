@echo off
echo ================================
echo   BACKUP DEL SISTEMA MASS
echo ================================

if not exist backup (
    mkdir backup
)

xcopy data backup\data /E /I /Y

echo.
echo Backup realizado correctamente.
pause