@echo off

echo Compilando proyecto...
javac -d build -cp "lib/*" src/com/jimsimrodev/conversor-monedas/modelo/*.java src/com/jimsimrodev/conversor-monedas/principal/*.java src/com/jimsimrodev/conversor-monedas/vista/*.java

if %errorlevel% neq 0 (
    echo Error al compilar
    pause
    exit /b
)

echo.
echo Ejecutando programa...
java -cp "build;lib/*" com.jimsimrodev.conversor-monedas.principal.TestConversor

pause
