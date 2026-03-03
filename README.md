# Sistema de Seguimiento de Finanzas

Un proyecto de sistema básico de seguimiento de finanzas personales implementado en Java con principios de Programación Orientada a Objetos (POO).

## Descripción del Proyecto

Este proyecto proporciona una estructura completa para:
- 👤 Crear y gestionar usuarios con autenticación
- 💳 Crear y administrar múltiples cuentas bancarias
- 💰 Registrar transacciones (ingresos y egresos)
- 📊 Categorizar transacciones automáticamente
- 📈 Generar reportes de gastos por categoría
- 💾 Consultar saldos, balances e historial de transacciones
- 🎯 Interfaz interactiva por consola

## Estructura del Proyecto

```
SistemeFinanzasJava/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── finanzas/
│   │               ├── Main.java                # Clase principal
│   │               ├── InterfazConsola.java     # Interfaz interactiva
│   │               ├── GestorFinanzas.java      # Gestor del sistema
│   │               ├── ReporteFinanzas.java     # Generador de reportes
│   │               ├── Usuario.java             # Modelo de usuario
│   │               ├── Cuenta.java              # Modelo de cuenta
│   │               ├── Transaccion.java         # Modelo de transacción
│   │               └── Categoria.java           # Modelo de categoría
│   └── test/
│       └── java/
│           └── com/
│               └── finanzas/
│                   └── GestorFinanzasTest.java  # Pruebas unitarias
├── pom.xml                                      # Configuración de Maven
└── README.md
```

## Clases Principales

### 1. **Usuario**
Representa un usuario del sistema.
- Atributos: id, nombre, email, contraseña, cuentas
- Métodos: agregar cuenta, obtener cuenta, saldo total

### 2. **Cuenta**
Representa una cuenta bancaria.
- Atributos: id, número, tipo, saldo, transacciones
- Métodos: agregar transacción, obtener balance

### 3. **Transaccion**
Representa una transacción financiera.
- Atributos: id, descripción, monto, tipo, categoría, fecha
- Tipos: INGRESO, EGRESO

### 4. **Categoria**
Representa una categoría de transacción.
- Atributos: id, nombre, descripción
- Categorías por defecto: Alimentación, Transporte, Utilidades, Entretenimiento, Salario

### 5. **GestorFinanzas**
Clase principal que gestiona todas las operaciones.
- Métodos: crear usuario, crear cuenta, registrar transacción, obtener categorías

### 6. **InterfazConsola** ⭐
Interfaz interactiva para interactuar con el sistema.
- Menú de autenticación de usuarios
- Gestión de cuentas
- Ingreso de gastos e ingresos
- Visualización de transacciones
- Generación de reportes

### 7. **ReporteFinanzas** 📊
Genera reportes detallados de finanzas.
- Resumen por categoría
- Resumen de ingresos vs gastos
- Totales por tipo de transacción
- Gastos e ingresos por categoría

## Requisitos

- Java 11 o superior
- Maven 3.6 o superior

## Compilación y Ejecución

### Con Maven:

```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar la aplicación
mvn exec:java -Dexec.mainClass="com.finanzas.Main"

# Crear un JAR ejecutable
mvn package

# Ejecutar el JAR
java -jar target/sistema-finanzas-1.0.0.jar
```

### Con IDE (IntelliJ IDEA, Eclipse, VS Code):

1. Abre la carpeta del proyecto
2. Ejecuta la clase `Main.java` directamente

## Guía de Uso

### 1. **Registrar un Usuario**
- Selecciona la opción "Registrar nuevo usuario"
- Ingresa tu nombre, email y contraseña
- El sistema creará tu cuenta

### 2. **Iniciar Sesión**
- Selecciona "Iniciar sesión"
- Ingresa tu email y contraseña
- Accederás al menú de usuario

### 3. **Ver Cuentas**
- Visualiza todas tus cuentas con sus saldos
- Puedes ver el saldo total de todas tus cuentas

### 4. **Crear una Nueva Cuenta**
- Selecciona "Crear nueva cuenta"
- Ingresa el número de cuenta, tipo y saldo inicial
- La cuenta se creará en tu perfil

### 5. **Ingresar Gastos** 💸
- Selecciona "Ingresar gasto"
- Elige la cuenta de la que deseas sacar dinero
- Ingresa la descripción del gasto
- Especifica el monto
- Selecciona la categoría del gasto
- El gasto se registrará si tienes saldo suficiente

### 6. **Ingresar Ingresos** 💵
- Selecciona "Ingresar ingreso"
- Elige la cuenta donde deseas recibir dinero
- Ingresa la descripción del ingreso
- Especifica el monto
- Selecciona la categoría (Salario por defecto)
- El ingreso se registrará en tu cuenta

### 7. **Ver Transacciones**
- Selecciona "Ver transacciones"
- Se mostrarán todas las transacciones de la cuenta seleccionada
- Verás descripción, tipo, monto y categoría

### 8. **Ver Reporte de Gastos** 📊
- Selecciona "Ver reporte de gastos"
- Se mostrará un análisis completo de:
  - Gastos por categoría
  - Ingresos por categoría
  - Total de ingresos
  - Total de gastos
  - Diferencia (ahorro/déficit)

## Ejemplo de Uso Completo

```
1. Registrar usuario:
   - Nombre: Juan Pérez
   - Email: juan@example.com
   - Contraseña: 123456

2. Iniciar sesión con las credenciales above

3. Crear cuenta:
   - Número: 123456789
   - Tipo: Ahorros
   - Saldo inicial: 5000.00

4. Ingresar ingreso:
   - Descripción: Salario mensual
   - Monto: 2500.00
   - Categoría: Salario

5. Ingresar gasto:
   - Descripción: Compra supermercado
   - Monto: 150.00
   - Categoría: Alimentación

6. Ver reporte para analizar ingresos vs gastos
```

## Funcionalidades Implementadas

✅ Registro y autenticación de usuarios
✅ Creación y gestión de múltiples cuentas
✅ Registro de ingresos y egresos
✅ Validación de saldo para transacciones
✅ Categorización de transacciones
✅ Historial de transacciones
✅ Reportes de gastos por categoría
✅ Interfaz interactiva por consola
✅ Pruebas unitarias con JUnit

## Próximas Mejoras

- 🗄️ Persistencia de datos (Base de datos)
- 🎨 Interfaz gráfica (Swing o JavaFX)
- 📱 API REST
- 📧 Notificaciones por email
- 📊 Gráficos de gastos
- 🔐 Encriptación de contraseñas
- 📅 Filtros por fecha
- 💳 Importación de estados de cuenta
- 🏦 Soporte para múltiples monedas

## Autor

Sistema Finanzas SENA

## Licencia

Proyecto educativo - Libre para uso y modificación

