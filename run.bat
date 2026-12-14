@echo off
setlocal EnableDelayedExpansion

rem Ejecutar siempre desde la carpeta del script
cd /d "%~dp0"

where javac >nul 2>nul
if errorlevel 1 (
  echo [ERROR] No se encontro el JDK. Instala JDK 25 o superior y agregalo al PATH.
  pause
  exit /b 1
)

echo ============================================
echo   Compilando Conversor de Monedas...
echo ============================================

if exist "build" rmdir /s /q "build"
mkdir "build\classes"

rem Listar todas las fuentes Java (con / para que javac no interprete \ como escape)
(
  for /r "src\com" %%f in (*.java) do (
    set "SRC=%%f"
    set "SRC=!SRC:\=/!"
    echo "!SRC!"
  )
) > "build\sources.txt"

javac -d "build\classes" -cp "lib/*" @build\sources.txt
if errorlevel 1 (
  echo.
  echo [ERROR] Fallo la compilacion.
  pause
  exit /b 1
)

rem Copiar recursos graficos
xcopy "src\image" "build\classes\image" /E /I /Y /Q >nul

rem Incluir Gson dentro del JAR para que sea autocontenido
pushd "build\classes"
for %%j in ("..\..\lib\gson-*.jar") do jar xf "%%~fj"
popd
if exist "build\classes\module-info.class" del /q "build\classes\module-info.class"
if exist "build\classes\META-INF" rmdir /s /q "build\classes\META-INF"

echo.
echo Generando build\conversor-moneda.jar...
jar cfe "build\conversor-moneda.jar" com.jimsimrodev.conversorMonedas.vista.CurrencyConverterFrame -C "build\classes" .
if errorlevel 1 (
  echo.
  echo [ERROR] No se pudo generar el JAR.
  pause
  exit /b 1
)

echo.
echo Ejecutando conversor-moneda.jar...
echo.
java -jar "build\conversor-moneda.jar"

echo.
echo Hasta pronto.
pause
endlocal
