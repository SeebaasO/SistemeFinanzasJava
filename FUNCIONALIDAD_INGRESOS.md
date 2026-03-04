# 💰 FUNCIONALIDAD DE INGRESOS - GUÍA DE IMPLEMENTACIÓN

## Resumen

Se ha implementado una **funcionalidad completa y robusta para gestionar ingresos** con estadísticas avanzadas, análisis detallado y reportes especializados.

---

## 🆕 Clases Nuevas Creadas

### 1. **GestorIngresos.java** ⭐
**Propósito:** Gestionar y analizar ingresos de forma especializada

#### Funcionalidades principales:
- ✅ Registrar nuevos ingresos con validación
- ✅ Calcular total de ingresos
- ✅ Agrupar ingresos por categoría
- ✅ Obtener ingresos por período (mes, últimos N meses)
- ✅ Calcular promedio mensual
- ✅ Identificar ingreso mayor y menor
- ✅ Determinar categoría con más ingresos
- ✅ Calcular tendencia (ascendente, descendente, estable)
- ✅ Filtrar ingresos por fecha
- ✅ Ver historial completo

#### Métodos clave:
```java
registrarIngreso(Cuenta, String, double, Categoria)
obtenerTotalIngresos()                          // Total acumulado
obtenerPromedioMensual()                        // Promedio por mes
obtenerIngresosPorCategoria()                   // Mapa de categorías
obtenerIngresoMayor() / obtenerIngresoMenor()   // Extremos
calcularTendencia()                             // Tendencia general
obtenerIngresosPrimerasMeses(int)              // Últimos N meses
```

---

### 2. **ReporteIngresos.java** 📊
**Propósito:** Generar reportes detallados y análisis de ingresos

#### Funcionalidades:
- ✅ Reporte completo con todos los datos
- ✅ Resumen general
- ✅ Ingresos por categoría con porcentajes
- ✅ Estadísticas detalladas
- ✅ Historial de últimos 10 ingresos
- ✅ Resumen simple rápido
- ✅ Comparación de períodos
- ✅ Proyección de ingresos futuros

#### Métodos clave:
```java
mostrarReporteCompleto()        // Reporte completo
mostrarResumenSimple()          // Resumen rápido
compararPeriodos(int, int, int) // Comparar dos meses
mostrarProyeccion(int)          // Proyectar N meses
```

---

### 3. **InterfazIngresos.java** 🖥️
**Propósito:** Interfaz interactiva especializada para gestión de ingresos

#### Funcionalidades:
- ✅ Menú principal de ingresos
- ✅ Registrar nuevo ingreso interactivamente
- ✅ Ver reporte completo
- ✅ Ver resumen de ingresos
- ✅ Desglose por categoría
- ✅ Visualizar proyecciones
- ✅ Seleccionar cuenta automáticamente

#### Métodos clave:
```java
mostrarMenuIngresos(Usuario)
registrarNuevoIngreso(Usuario)
verReporteCompleto(Usuario)
verIngresosPorCategoria(Usuario)
verProyeccion(Usuario)
```

---

### 4. **EjemploIngresos.java** 📚
**Propósito:** Demostración completa de la funcionalidad

Incluye:
- ✅ Ejemplo de creación de usuario y cuenta
- ✅ Múltiples ingresos de diferentes categorías
- ✅ Visualización de estadísticas
- ✅ Generación de reportes
- ✅ Demostración de validaciones y manejo de errores

**Para ejecutar:**
```bash
mvn exec:java -Dexec.mainClass="com.finanzas.EjemploIngresos"
```

---

## 🔄 Archivos Modificados

### **InterfazConsola.java**
**Cambios:**
- ✅ Agregado atributo `GestorIngresos gestorIngresos`
- ✅ Inicialización del GestorIngresos en constructor
- ✅ Actualización del menú de usuario (ahora 8 opciones)
- ✅ Nuevo método `gestionarIngresos()` que abre InterfazIngresos
- ✅ Opción 7: "Gestionar ingresos (Advanced)"
- ✅ Opción 8: "Cerrar sesión"

---

## 💡 Cómo Usar la Nueva Funcionalidad

### **Opción 1: Desde la Interfaz Interactiva (Recomendada)**

```
1. Ejecutar: mvn exec:java -Dexec.mainClass="com.finanzas.Main"
2. Iniciar sesión
3. Seleccionar opción 7 "Gestionar ingresos (Advanced)"
4. Se abre el menú especializado de ingresos
```

**Menú de Ingresos:**
```
1. Registrar nuevo ingreso
   - Selecciona cuenta
   - Descripción (ej: "Salario mensual")
   - Monto ($)
   - Categoría:
     * Salario
     * Freelance
     * Inversiones
     * Bonificación
     * Otro

2. Ver reporte completo
   - Resumen general
   - Ingresos por categoría
   - Estadísticas detalladas
   - Histórico

3. Ver resumen de ingresos
   - Total
   - Cantidad
   - Promedio

4. Ver ingresos por categoría
   - Desglose con porcentajes

5. Ver proyección
   - Proyectar N meses futuros

6. Volver
```

---

### **Opción 2: Uso Programático**

```java
// Crear gestores
GestorIngresos gestorIngresos = new GestorIngresos();
GestorFinanzas gestorFinanzas = new GestorFinanzas();

// Crear usuario y cuenta
Usuario usuario = gestorFinanzas.crearUsuario("Maria", "maria@mail.com", "pass");
Cuenta cuenta = gestorFinanzas.crearCuenta(usuario, "123456", "Ahorros", 500);

// Crear categoría
Categoria salario = new Categoria(1, "Salario", "Ingreso mensual");

// Registrar ingresos
Transaccion ingreso = gestorIngresos.registrarIngreso(
    cuenta,
    "Salario - Marzo",
    3500.0,
    salario
);

// Consultar estadísticas
double total = gestorIngresos.obtenerTotalIngresos();
double promedio = gestorIngresos.obtenerPromedioMensual();
Map<String, Double> porCategoria = gestorIngresos.obtenerIngresosPorCategoria();
String tendencia = gestorIngresos.calcularTendencia();

// Generar reporte
ReporteIngresos reporte = new ReporteIngresos(cuenta, gestorIngresos);
reporte.mostrarReporteCompleto();
reporte.mostrarProyeccion(6);
```

---

## 📈 Categorías de Ingresos Disponibles

| Categoría | Descripción |
|----------|-----------|
| 💼 Salario | Ingreso mensual por trabajo |
| 💻 Freelance | Trabajo independiente |
| 📈 Inversiones | Dividendos, intereses |
| 🎁 Bonificación | Bonos especiales |
| 🔄 Otro | Otras fuentes de ingreso |

---

## 🎯 Ejemplo Completo: De principio a fin

### Paso 1: Ejecutar la aplicación
```bash
mvn exec:java -Dexec.mainClass="com.finanzas.Main"
```

### Paso 2: Registrar usuario
```
Nombre: Carlos Ramírez
Email: carlos@mail.com
Contraseña: 12345
```

### Paso 3: Crear cuenta
```
Número: ACC-001-2024
Tipo: Ahorros
Saldo inicial: 1000
```

### Paso 4: Acceder a Gestionar Ingresos
```
Seleccionar opción 7
```

### Paso 5: Registrar ingresos
```
Ingresos a registrar:
1. Salario: $3500
2. Freelance: $800
3. Bonificación: $500
4. Inversiones: $250
```

### Paso 6: Ver reporte
```
Seleccionar opción 2 "Ver reporte completo"
Se muestra:
- Total: $5050
- Promedio: $1262.50
- Por categoría: Desglose con porcentajes
- Tendencia: Ascendente
- Últimos 10: Histórico
```

### Paso 7: Ver proyección
```
Seleccionar opción 5
¿Cuántos meses? 6
→ Proyección para 6 meses: ~$7575
```

---

## 📊 Tipos de Reportes Disponibles

### 1. **Reporte Completo**
```
RESUMEN GENERAL
- Total de ingresos
- Cantidad de ingresos
- Ingreso promedio
- Promedio mensual
- Tendencia

INGRESOS POR CATEGORÍA
- Desglose con porcentajes
- Total por categoría

ESTADÍSTICAS DETALLADAS
- Ingreso mayor y menor
- Categoría principal
- Últimos 3 y 6 meses

HISTÓRICO RECIENTE
- Últimos 10 ingresos
```

### 2. **Resumen Simple**
```
- Total de ingresos
- Cantidad
- Promedio mensual
- Tendencia
```

### 3. **Por Categoría**
```
Desglose con:
- Monto
- Porcentaje del total
```

### 4. **Proyección**
```
- Promedio mensual actual
- Proyección para N meses
- Nota: Basado en promedio actual
```

---

## ✅ Validaciones Implementadas

| Validación | Comportamiento |
|-----------|--------|
| Monto positivo | Rechaza montos ≤ 0 |
| Cuenta válida | Verifica que pertenezca al usuario |
| Categoría válida | Debe existir en el sistema |
| Datos completos | Requiere descripción y monto |

---

## 🔍 Ejemplos de Salida

### Reporte Completo:
```
╔═════════════════════════════════════════════════════════════╗
║         REPORTE DETALLADO DE INGRESOS DE CUENTA             ║
╚═════════════════════════════════════════════════════════════╝

Cuenta: ACC-2024-001
Tipo: Ahorros
Saldo actual: $6,350.00
═════════════════════════════════════════════════════════════

--- RESUMEN GENERAL ---
Total de ingresos:      $5,850.00
Cantidad de ingresos:   4
Ingreso promedio:       $1,462.50
Promedio mensual:       $1,462.50
Tendencia:              Ascendente (↑)

--- INGRESOS POR CATEGORÍA ---
  Salario              : $  3,500.00  ( 59.8%)
  Freelance            : $    800.00  ( 13.7%)
  Bonificación         : $    500.00  (  8.5%)
  Inversiones          : $    250.00  (  4.3%)
  TOTAL                : $  5,050.00

--- ESTADÍSTICAS DETALLADAS ---
Ingreso mayor:          $3,500.00
  Descripción:          Salario mensual - Marzo
Ingreso menor:          $250.00
  Descripción:          Dividendos de acciones
Categoría principal:    Salario
Últimos 3 meses:        $5,050.00
Últimos 6 meses:        $5,050.00

--- ÚLTIMOS 10 INGRESOS ---
Descripción                              | Categoría       |      Monto
────────────────────────────────────────────────────────────────────────
Salario mensual - Marzo                  | Salario         | $3,500.00
Proyecto freelance - Sitio web           | Freelance       |   $800.00
Bonificación de desempeño                | Bonificación    | $1,000.00
Dividendos de acciones                   | Inversiones     |   $250.00
═════════════════════════════════════════════════════════════
```

---

## 🚀 Flujo de Integración

```
InterfazConsola
    ↓
Menú Usuario (opción 7)
    ↓
gestionarIngresos()
    ↓
InterfazIngresos.mostrarMenuIngresos()
    ↓
├─ Registrar ingreso → GestorIngresos.registrarIngreso()
├─ Ver reporte → ReporteIngresos.mostrarReporteCompleto()
├─ Resumen → ReporteIngresos.mostrarResumenSimple()
├─ Por categoría → ReporteIngresos por categoría
├─ Proyección → ReporteIngresos.mostrarProyeccion()
└─ Volver
```

---

## 📈 Análisis Y Estadísticas Disponibles

- **Total acumulado**: Suma de todos los ingresos
- **Cantidad**: Número de transacciones de ingreso
- **Promedio**: Media aritmética por ingreso
- **Promedio mensual**: Media por período mensual
- **Por categoría**: Desglose y porcentajes
- **Ingreso mayor**: Transacción más grande
- **Ingreso menor**: Transacción más pequeña
- **Tendencia**: Comparación ascendente/descendente
- **Histórico**: Últimos 10 ingresos
- **Proyección**: Estimación futura

---

## 🔧 Configuración de Categorías

Las categorías de ingreso pueden ser ampliadas fácilmente:

```java
Categoria nuevaCategoria = new Categoria(
    5,                           // ID
    "Regalo",                    // Nombre
    "Dinero recibido en regalo"  // Descripción
);

gestorIngresos.registrarIngreso(cuenta, "Regalo tío", 500, nuevaCategoria);
```

---

## 📝 Próximas Mejoras Sugeridas

- [ ] Ingresos recurrentes/automáticos
- [ ] Alertas de ingresos esperados
- [ ] Gráficos de ingresos
- [ ] Exportar datos a Excel/PDF
- [ ] Análisis de variación mensual
- [ ] Predicción con machine learning
- [ ] Múltiples monedas
- [ ] Sincronización con cuentas bancarias

---

## 🎓 Conceptos POO Utilizados

✅ **Encapsulación**: Datos privados con métodos públicos  
✅ **Abstracción**: Interfaz clara del GestorIngresos  
✅ **Polimorfismo**: Diferentes tipos de reportes  
✅ **Composición**: GestorIngresos contiene Transacciones  
✅ **Validación**: Manejo de excepciones  

---

¡La funcionalidad de ingresos está **100% implementada y lista para usar**! 💰
