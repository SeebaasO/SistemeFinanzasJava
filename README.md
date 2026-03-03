# Sistema de Seguimiento de Finanzas

Un proyecto de sistema básico de seguimiento de finanzas personales implementado en Java con principios de Programación Orientada a Objetos (POO).

## Descripción del Proyecto

Este proyecto proporciona una estructura base para:
- Crear y gestionar usuarios
- Crear y administrar cuentas bancarias
- Registrar transacciones (ingresos y egresos)
- Categorizar transacciones
- Consultar saldos y balances

## Estructura del Proyecto

```
SistemeFinanzasJava/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── finanzas/
│   │               ├── Main.java              # Clase principal con ejemplo
│   │               ├── GestorFinanzas.java    # Gestor del sistema
│   │               ├── Usuario.java           # Modelo de usuario
│   │               ├── Cuenta.java            # Modelo de cuenta bancaria
│   │               ├── Transaccion.java       # Modelo de transacción
│   │               └── Categoria.java         # Modelo de categoría
│   └── test/
│       └── java/
│           └── com/
│               └── finanzas/                  # Pruebas unitarias
├── pom.xml                                    # Configuración de Maven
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

## Requisitos

- Java 11 o superior
- Maven 3.6 o superior

## Compilación y Ejecución

### Con Maven:

```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar la clase Main
mvn exec:java -Dexec.mainClass="com.finanzas.Main"

# Crear un JAR ejecutable
mvn package

# Ejecutar el JAR
java -jar target/sistema-finanzas-1.0.0.jar
```

### Con IDE (IntelliJ IDEA, Eclipse, VS Code):

1. Abre la carpeta del proyecto
2. Ejecuta la clase `Main.java` directamente

## Ejemplo de Uso

```java
// Crear gestor de finanzas
GestorFinanzas gestor = new GestorFinanzas();

// Crear usuario
Usuario usuario = gestor.crearUsuario("Juan Pérez", "juan@example.com", "password123");

// Crear cuenta
Cuenta cuenta = gestor.crearCuenta(usuario, "123456789", "Ahorros", 1000.0);

// Registrar transacción de ingreso
gestor.registrarTransaccion(
    cuenta,
    "Salario mensual",
    2500.0,
    Transaccion.TipoTransaccion.INGRESO,
    gestor.obtenerCategoria("Salario")
);

// Registrar transacción de egreso
gestor.registrarTransaccion(
    cuenta,
    "Compra en supermercado",
    150.0,
    Transaccion.TipoTransaccion.EGRESO,
    gestor.obtenerCategoria("Alimentación")
);

// Consultar balance
System.out.println("Balance: $" + cuenta.obtenerBalance());
```

## Próximas Mejoras

- Persistencia de datos (Base de datos)
- Interfaz gráfica (Swing o JavaFX)
- Reportes de gastos por categoría
- Análisis de tendencias
- Autenticación y seguridad
- API REST
- Pruebas unitarias completas

## Autor

Sistema Finanzas SENA

## Licencia

Proyecto educativo - Libre para uso y modificación
