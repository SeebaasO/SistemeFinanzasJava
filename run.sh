#!/bin/bash
# Script para compilar y ejecutar el Sistema de Finanzas

# Colores para la salida
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

echo -e "${BLUE}╔════════════════════════════════════════════════════════════════╗${NC}"
echo -e "${BLUE}║      SISTEMA DE SEGUIMIENTO DE FINANZAS - Compilador           ║${NC}"
echo -e "${BLUE}╚════════════════════════════════════════════════════════════════╝${NC}"
echo ""

# Verificar que Maven está instalado
if ! command -v mvn &> /dev/null; then
    echo -e "${YELLOW}⚠️  Maven no está instalado o no está en el PATH${NC}"
    echo "Descarga Maven desde: https://maven.apache.org/download.cgi"
    exit 1
fi

echo -e "${GREEN}✓ Maven detectado$(mvn --version | head -1)${NC}"
echo ""

# Menú de selección
echo -e "${BLUE}Selecciona una opción:${NC}"
echo "1. Compilar el proyecto"
echo "2. Ejecutar aplicación interactiva"
echo "3. Ejecutar demostración automática"
echo "4. Ejecutar pruebas unitarias"
echo "5. Crear JAR ejecutable"
echo "6. Compilar + Ejecutar aplicación"
echo "7. Compilar + Ejecutar demostración"
echo "8. Todo en uno (compilar + pruebas + JAR + ejecutar)"
echo ""
read -p "Opción (1-8): " opcion

case $opcion in
    1)
        echo -e "${YELLOW}Compilando proyecto...${NC}"
        mvn clean compile
        echo -e "${GREEN}✓ Compilación completada${NC}"
        ;;
    2)
        echo -e "${YELLOW}Ejecutando aplicación interactiva...${NC}"
        mvn exec:java -Dexec.mainClass="com.finanzas.Main"
        ;;
    3)
        echo -e "${YELLOW}Ejecutando demostración...${NC}"
        mvn exec:java -Dexec.mainClass="com.finanzas.EjemploUsoDemostración"
        ;;
    4)
        echo -e "${YELLOW}Ejecutando pruebas unitarias...${NC}"
        mvn test
        ;;
    5)
        echo -e "${YELLOW}Creando JAR ejecutable...${NC}"
        mvn clean package
        echo -e "${GREEN}✓ JAR creado en: target/sistema-finanzas-1.0.0.jar${NC}"
        echo -e "${YELLOW}Para ejecutar: java -jar target/sistema-finanzas-1.0.0.jar${NC}"
        ;;
    6)
        echo -e "${YELLOW}Compilando y ejecutando aplicación...${NC}"
        mvn clean compile exec:java -Dexec.mainClass="com.finanzas.Main"
        ;;
    7)
        echo -e "${YELLOW}Compilando y ejecutando demostración...${NC}"
        mvn clean compile exec:java -Dexec.mainClass="com.finanzas.EjemploUsoDemostración"
        ;;
    8)
        echo -e "${YELLOW}Ejecutando todo...${NC}"
        mvn clean compile
        mvn test
        mvn package
        echo ""
        echo -e "${GREEN}✓ Compilación y pruebas completadas${NC}"
        echo -e "${YELLOW}Ejecutando aplicación...${NC}"
        mvn exec:java -Dexec.mainClass="com.finanzas.Main"
        ;;
    *)
        echo -e "${YELLOW}Opción no válida${NC}"
        exit 1
        ;;
esac

echo ""
echo -e "${BLUE}═════════════════════════════════════════════════════════════════${NC}"
echo -e "${GREEN}¡Proceso completado!${NC}"
echo ""
