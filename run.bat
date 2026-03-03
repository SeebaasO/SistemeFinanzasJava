@echo off
REM Script para compilar y ejecutar el Sistema de Finanzas en Windows

setlocal enabledelayedexpansion
cls

echo.
echo ======================================================================
echo      SISTEMA DE SEGUIMIENTO DE FINANZAS - Compilador
echo ======================================================================
echo.

REM Verificar que Maven está instalado
mvn --version >nul 2>&1
if errorlevel 1 (
    echo.
    echo [ADVERTENCIA] Maven no está instalado o no está en el PATH
    echo Descarga Maven desde: https://maven.apache.org/download.cgi
    echo.
    pause
    exit /b 1
)

echo [OK] Maven detectado
echo.

REM Menú de selección
:menu
cls
echo.
echo ======================================================================
echo      SISTEMA DE SEGUIMIENTO DE FINANZAS
echo ======================================================================
echo.
echo Selecciona una opción:
echo.
echo 1. Compilar el proyecto
echo 2. Ejecutar aplicación interactiva
echo 3. Ejecutar demostración automática
echo 4. Ejecutar pruebas unitarias
echo 5. Crear JAR ejecutable
echo 6. Compilar + Ejecutar aplicación
echo 7. Compilar + Ejecutar demostración
echo 8. Todo en uno (compilar + pruebas + JAR + ejecutar)
echo 0. Salir
echo.
set /p opcion="Opción (0-8): "

if "%opcion%"=="1" goto compilar
if "%opcion%"=="2" goto ejecutar
if "%opcion%"=="3" goto demo
if "%opcion%"=="4" goto pruebas
if "%opcion%"=="5" goto jar
if "%opcion%"=="6" goto compilar_ejecutar
if "%opcion%"=="7" goto compilar_demo
if "%opcion%"=="8" goto todo
if "%opcion%"=="0" exit /b 0

goto menu

:compilar
echo.
echo Compilando proyecto...
mvn clean compile
pause
goto menu

:ejecutar
echo.
echo Ejecutando aplicación interactiva...
mvn exec:java -Dexec.plainOutputFormat=true -Dexec.mainClass="com.finanzas.Main"
pause
goto menu

:demo
echo.
echo Ejecutando demostración automática...
mvn exec:java -Dexec.plainOutputFormat=true -Dexec.mainClass="com.finanzas.EjemploUsoDemostración"
pause
goto menu

:pruebas
echo.
echo Ejecutando pruebas unitarias...
mvn test
pause
goto menu

:jar
echo.
echo Creando JAR ejecutable...
mvn clean package
echo.
echo [OK] JAR creado en: target\sistema-finanzas-1.0.0.jar
echo Para ejecutar: java -jar target\sistema-finanzas-1.0.0.jar
echo.
pause
goto menu

:compilar_ejecutar
echo.
echo Compilando y ejecutando aplicación...
mvn clean compile exec:java -Dexec.plainOutputFormat=true -Dexec.mainClass="com.finanzas.Main"
pause
goto menu

:compilar_demo
echo.
echo Compilando y ejecutando demostración...
mvn clean compile exec:java -Dexec.plainOutputFormat=true -Dexec.mainClass="com.finanzas.EjemploUsoDemostración"
pause
goto menu

:todo
echo.
echo Ejecutando todo...
echo.
mvn clean compile
if errorlevel 1 goto error
mvn test
if errorlevel 1 goto error
mvn package
if errorlevel 1 goto error
echo.
echo [OK] Compilación y pruebas completadas
echo Ejecutando aplicación...
echo.
mvn exec:java -Dexec.plainOutputFormat=true -Dexec.mainClass="com.finanzas.Main"
pause
goto menu

:error
echo.
echo [ERROR] Ocurrió un error durante el proceso
echo.
pause
goto menu
