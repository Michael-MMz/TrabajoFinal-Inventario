@echo off
echo ================================
echo RESTAURANDO BACKUP DEL SISTEMA
echo ================================

if not exist backup\data\store.bin (
    echo No existe una copia de seguridad.
    pause
    exit
)

copy /Y backup\data\store.bin data\store.bin

echo.
echo Restauracion completada correctamente.
pause