# CAMBIOS IMPLEMENTADOS - Funcionalidad de Ingresar Gastos

## 📋 Resumen de Cambios

Se ha implementado una **funcionalidad completa e interactiva** para ingresar, registrar y gestionar gastos e ingresos en el Sistema de Finanzas.

---

## 🆕 Clases Nuevas Creadas

### 1. **InterfazConsola.java** ⭐
**Propósito:** Interfaz interactiva por consola para el usuario

**Funcionalidades implementadas:**
- ✅ Menú principal con opciones de registro e inicio de sesión
- ✅ Autenticación de usuarios (email y contraseña)
- ✅ Menú de usuario con 7 opciones
- ✅ Crear nueva cuenta bancaria
- ✅ **Ingresar gastos** (con validación de saldo)
- ✅ **Ingresar ingresos** (depósitos)
- ✅ Ver historial de transacciones
- ✅ Ver reportes de gastos
- ✅ Seleccionar cuentas y categorías interactivamente

**Métodos clave:**
```java
- iniciar()                  // Inicia la interfaz
- menuUsuario()              // Menú del usuario autenticado
- ingresarGasto()            // IMPORTANTE: Registra gastos
- ingresarIngreso()          // IMPORTANTE: Registra ingresos
- seleccionarCuenta()        // Helper para seleccionar cuenta
- seleccionarCategoria()     // Helper para elegir categoría
```

### 2. **ReporteFinanzas.java** 📊
**Propósito:** Generar reportes detallados de transacciones

**Funcionalidades:**
- ✅ Mostrar ingresos por categoría
- ✅ Mostrar gastos por categoría
- ✅ Comparación ingresos vs gastos
- ✅ Cálculo de totales
- ✅ Análisis por categoría específica

**Métodos clave:**
```java
- mostrarReporte()                    // Reporte completo
- obtenerGastosEnCategoria(String)    // Total de gastos en categoría
- obtenerIngresosEnCategoria(String)  // Total de ingresos en categoría
- obtenerTotalGastos()               // Suma de todos los gastos
- obtenerTotalIngresos()             // Suma de todos los ingresos
```

### 3. **EjemploUsoDemostración.java** 📚
**Propósito:** Mostrar casos de uso completos con ejemplos

**Incluye:**
- ✅ Ejemplo de ingreso de usuario
- ✅ Ejemplo de creación de cuenta
- ✅ Ejemplo de múltiples gastos
- ✅ Ejemplo de validación de saldo insuficiente
- ✅ Demostración de reportes

**Para ejecutar:**
```bash
mvn exec:java -Dexec.mainClass="com.finanzas.EjemploUsoDemostración"
```

---

## 🔄 Archivos Modificados

### 1. **Main.java**
**Cambio anterior:**
- Mostraba solo una demostración básica de código

**Cambio actual:**
- Ahora inicia `InterfazConsola` para interacción del usuario
- Interfaz interactiva por consola

### 2. **README.md**
**Cambios:**
- ✅ Actualizado con descripción de nuevas clases
- ✅ Agregados ejemplos de uso del sistema
- ✅ Documentación completa de funcionalidades
- ✅ Guía de uso paso a paso
- ✅ Próximas mejoras listadas

### 3. **pom.xml**
**Cambios:**
- ✅ Agregado plugin `exec-maven-plugin` para ejecutar desde Maven
- ✅ Permite usar `mvn exec:java` correctamente

---

## 📁 Archivos Nuevos de Documentación

### 1. **GUIA_USO.md** 📖
Guía completa con:
- ✅ Instrucciones de ejecución paso a paso
- ✅ Flujo de interacción con la UI
- ✅ Ejemplos de cada funcionalidad
- ✅ Detalles de validaciones
- ✅ Resolución de problemas
- ✅ Ejemplos de código programático

### 2. **run.bat** (Windows) 🪟
Script ejecutable que permite:
- Menú interactivo en Windows
- Compiled rápido
- Ejecutar demos
- Crear JAR
- Mejor UX para usuarios Windows

### 3. **run.sh** (Linux/Mac) 🐧
Script ejecutable que permite:
- Menú interactivo en Linux/Mac
- Mismas funcionalidades que run.bat
- Colores en terminal
- Mejor UX para usuarios Unix

---

## 🎯 Funcionalidad Principal: Ingresar Gastos

### Flujo de Ingreso de Gasto

```
1. Usuario selecciona "3. Ingresar gasto"
   ↓
2. Sistema pide seleccionar cuenta
   ↓
3. Usuario escribe descripción del gasto
   ↓
4. Usuario escribe monto ($)
   ↓
5. Sistema muestra categorías disponibles
   ↓
6. Usuario selecciona categoría
   ↓
7. Sistema valida:
   - ¿Hay saldo suficiente?
   - ¿Son datos válidos?
   ↓
8. Si CUMPLE:
   → Se registra el gasto
   → Se resta del saldo
   → Se muestra nuevo balance
   ↓
9. Si NO CUMPLE:
   → Se muestra mensaje de error
   → Se regresa al menú
```

### Ejemplo de Ingreso en Código

```java
// Crear gestor
GestorFinanzas gestor = new GestorFinanzas();
Usuario usuario = gestor.crearUsuario("Juan", "juan@mail.com", "pass");
Cuenta cuenta = gestor.crearCuenta(usuario, "12345", "Ahorros", 1000);

// INGRESAR GASTO
Transaccion gasto = gestor.registrarTransaccion(
    cuenta,
    "Supermercado",
    150.0,
    Transaccion.TipoTransaccion.EGRESO,  // ← EGRESO = GASTO
    gestor.obtenerCategoria("Alimentación")
);

System.out.println("Gasto: $" + gasto.getMonto());
System.out.println("Saldo restante: $" + cuenta.obtenerBalance()); // $850
```

---

## ✨ Características Adicionales Implementadas

### 1. **Validación Automática de Saldo**
```java
if (saldo >= monto) {
    // Permite la transacción
} else {
    throw new IllegalArgumentException("Saldo insuficiente");
}
```

### 2. **Categorización Automática**
- 5 categorías predefinidas
- Fácil de extender
- Selección interactiva

### 3. **Reportes Detallados**
- Por categoría
- Ingresos vs Gastos
- Totales automáticos
- Análisis de tendencias

### 4. **Historial Completo**
- Todas las transacciones registradas
- Fecha y hora automática
- Información detallada

### 5. **Sistema de Usuarios**
- Múltiples usuarios
- Autenticación con email/password
- Múltiples cuentas por usuario

---

## 📊 Validaciones Implementadas

| Validación | Descripción | Ejemplo |
|-----------|------------|---------|
| Saldo Suficiente | No permite gasto si saldo < monto | $100 saldo + gasto $150 = ERROR |
| Email Único | En sesión futura será implementado | Se puede usar mismo email múltiples veces por ahora |
| Monto Válido | Debe ser número positivo | 150.50 ✓; -100 ✗ |
| Categoría Válida | Debe existir en sistema | "Alimentación" ✓; "Aeroplano" ✗ |
| Cuenta Válida | Debe pertenecer al usuario | Selección interactiva valida |

---

## 🎓 Conceptos POO Implementados

### Encapsulación
```java
private double saldo;           // Dato privado
public double getSaldo()        // Acceso controlado
public double obtenerBalance()  // Métodos específicos
```

### Abstracción
```java
// Usuario no necesita saber detalles de validación
gestor.registrarTransaccion(...) // Interfaz clara
// Sistema maneja internamente todo
```

### Herencia
```java
// Extensible con clases hijas en futuro
class CuentaAhorros extends Cuenta { }
class CuentaCorriente extends Cuenta { }
```

### Polimorfismo
```java
enum TipoTransaccion {
    INGRESO,    // Suma al saldo
    EGRESO      // Resta del saldo
}
```

---

## 🚀 Cómo Usar las Nuevas Funcionalidades

### Opción 1: Interfaz Interactiva (Recomendada)
```bash
# Windows
run.bat

# Linux/Mac
bash run.sh
→ Selecciona opción 2 o 6
```

### Opción 2: Línea de Comandos Maven
```bash
# Compilar y ejecutar
mvn clean compile exec:java -Dexec.mainClass="com.finanzas.Main"

# Solo ejecutar demostración
mvn exec:java -Dexec.mainClass="com.finanzas.EjemploUsoDemostración"
```

### Opción 3: Desde IDE
```
1. Abre el proyecto en IntelliJ/Eclipse/VS Code
2. Ejecuta Main.java directamente (Shift + F10 en IntelliJ)
3. Interactúa con la consola
```

---

## 📈 Flujo General del Sistema Actualizado

```
START
  ↓
┌─────────────────────┐
│  Menú Principal      │
├─────────────────────┤
│ 1. Registrar        │
│ 2. Iniciar Sesión   │
│ 3. Salir            │
└─────────────────────┘
  ↓
┌─────────────────────┐
│  Menú Usuario        │ ⭐ AQUÍ ESTÁ LA MAGIA
├─────────────────────┤
│ 1. Ver Cuentas      │
│ 2. Crear Cuenta     │
│ 3. Ingresar Gasto   │ ← NUEVA FUNCIONALIDAD
│ 4. Ingresar Ingreso │ ← NUEVA FUNCIONALIDAD
│ 5. Ver Transacciones│ ← MEJORADO
│ 6. Ver Reporte      │ ← NUEVA FUNCIONALIDAD
│ 7. Cerrar Sesión    │
└─────────────────────┘
  ↓
┌─────────────────────┐
│  Operaciones        │
├─────────────────────┤
│ • Validar Saldo     │
│ • Registrar Trans.  │
│ • Actualizar Saldo  │
│ • Mostrar Reportes  │
└─────────────────────┘
  ↓
 END
```

---

## ✅ Testing y Validación

### Pruebas Unitarias
Se pueden ejecutar con:
```bash
mvn test
```

### Prueba Manual: Caso Saldo Insuficiente
```
1. Crear usuario
2. Crear cuenta con $100
3. Intentar gasto de $200
→ Sistema rechaza con "Saldo insuficiente" ✓
```

### Prueba Manual: Ingreso y Gasto
```
1. Crear usuario
2. Crear cuenta con $1000
3. Ingresar $2000 (salario)
4. Ingresar gasto de $500
5. Verificar saldo = $2500 ✓
```

---

## 📝 Próximas Mejoras Sugeridas

- [ ] Base de datos (MySQL/PostgreSQL/SQLite)
- [ ] Interfaz gráfica (Swing/JavaFX)
- [ ] API REST (Spring Boot)
- [ ] Encriptación de contraseñas (BCrypt)
- [ ] Filtros por fecha
- [ ] Exportar reportes (PDF/Excel)
- [ ] Múltiples monedas
- [ ] Autenticación OAuth2
- [ ] Notificaciones por email
- [ ] Gráficos interactivos

---

## 🎉 Resumen

Se ha completado exitosamente la **implementación de la funcionalidad de ingresar gastos** con:

✅ Interfaz interactiva completa  
✅ Validación automática de saldo  
✅ Registro de gastos e ingresos  
✅ Reportes detallados  
✅ Historial de transacciones  
✅ Documentación completa  
✅ Ejemplos de uso  
✅ Scripts de ejecución  
✅ Diseño POO limpio y extensible  

¡El sistema está listo para usar y extender!
