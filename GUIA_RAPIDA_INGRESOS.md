# ⚡ GUÍA RÁPIDA: FUNCIONALIDAD DE INGRESOS

## 🚀 Ejecutar la Demostración Automática

### Opción 1: Desde Windows
```
1. Abre terminal en la carpeta del proyecto
2. Ejecuta: run.bat
3. Selecciona opción 6
4. Selecciona opción: mvn exec:java -Dexec.mainClass="com.finanzas.EjemploIngresos"
```

### Opción 2: Línea de comandos directa
```bash
cd c:\Users\sebas\OneDrive\SENA\2\Front\SistemeFinanzasJava
mvn clean compile exec:java -Dexec.mainClass="com.finanzas.EjemploIngresos"
```

---

## 📱 Usar la Interfaz Interactiva

### Paso 1: Iniciar la aplicación
```bash
mvn exec:java -Dexec.mainClass="com.finanzas.Main"
```

### Paso 2: Registrar usuario
```
Opción: 1 (Registrar nuevo usuario)
Nombre: Tu nombre
Email: tumail@mail.com
Contraseña: 123456
```

### Paso 3: Iniciar sesión
```
Opción: 2 (Iniciar sesión)
Email: tumail@mail.com
Contraseña: 123456
```

### Paso 4: Crear cuenta
```
Menú Usuario → Opción: 2 (Crear nueva cuenta)
Número: 123456789
Tipo: Ahorros
Saldo inicial: 1000
```

### Paso 5: Acceder a Gestionar Ingresos
```
Menú Usuario → Opción: 7 (Gestionar ingresos - Advanced)

Se abre menú especializado:
  1. Registrar nuevo ingreso
  2. Ver reporte completo
  3. Ver resumen de ingresos
  4. Ver ingresos por categoría
  5. Ver proyección de ingresos
  6. Volver
```

### Paso 6: Registrar ingresos
```
Opción: 1 (Registrar nuevo ingreso)

Selecciona cuenta: 1
Descripción: Salario mensual
Monto: 3500
Categoría: 1 (Salario)

✓ Ingreso registrado correctamente
```

---

## 📊 Visualizar Reportes

### Reporte Completo
```
Opción: 2 (Ver reporte completo)
→ Muestra todos los detalles
```

### Resumen Simple
```
Opción: 3 (Ver resumen de ingresos)
→ Muestra:
  - Total de ingresos
  - Cantidad
  - Promedio mensual
  - Tendencia
```

### Por Categoría
```
Opción: 4 (Ver ingresos por categoría)
→ Muestra desglose con porcentajes
```

### Proyección
```
Opción: 5 (Ver proyección de ingresos)
¿Cuántos meses? 6
→ Proyecta próximos 6 meses
```

---

## 📈 Categorías de Ingresos

Al registrar ingreso, elige una categoría:

```
1. Salario      - Ingreso mensual por trabajo
2. Freelance    - Trabajo independiente
3. Inversiones  - Dividendos, intereses
4. Bonificación - Bonos especiales
5. Otro         - Otras fuentes
```

---

## 💻 Desarrollo: Usar en tu código

```java
// Crear gestores
GestorIngresos gestorIngresos = new GestorIngresos();
GestorFinanzas gestorFinanzas = new GestorFinanzas();

// Crear usuario y cuenta
Usuario usuario = gestorFinanzas.crearUsuario("Maria", "maria@mail.com", "pass");
Cuenta cuenta = gestorFinanzas.crearCuenta(usuario, "ACC-001", "Ahorros", 500);

// Crear categorías
Categoria salario = new Categoria(1, "Salario", "Ingreso");
Categoria freelance = new Categoria(2, "Freelance", "Trabajo independiente");

// Registrar ingresos
gestorIngresos.registrarIngreso(cuenta, "Salario marzo", 3500, salario);
gestorIngresos.registrarIngreso(cuenta, "Proyecto web", 800, freelance);

// Consultar datos
double total = gestorIngresos.obtenerTotalIngresos();
double promedio = gestorIngresos.obtenerPromedioMensual();
var porCategoria = gestorIngresos.obtenerIngresosPorCategoria();

System.out.println("Total: $" + total);
System.out.println("Promedio: $" + promedio);

// Generar reporte
ReporteIngresos reporte = new ReporteIngresos(cuenta, gestorIngresos);
reporte.mostrarReporteCompleto();
```

---

## 🔍 Ejemplo: Salida Real

```
╔════════════════════════════════════════════════════════════════════╗
║           DEMOSTRACIÓN: SISTEMA DE GESTIÓN DE INGRESOS             ║
╚════════════════════════════════════════════════════════════════════╝

✓ Usuario creado: Marina López
✓ Cuenta creada: ACC-2024-001 - Saldo inicial: $500.00

══════════════════════════════════════════════════════════════════════
REGISTRANDO INGRESOS
══════════════════════════════════════════════════════════════════════

✓ Ingreso 1 registrado:
  Tipo: Salario
  Monto: $3,500.00
  Nuevo saldo: $4,000.00

✓ Ingreso 2 registrado:
  Tipo: Freelance
  Monto: $800.00
  Nuevo saldo: $4,800.00

✓ Ingreso 3 registrado:
  Tipo: Inversiones
  Monto: $250.00
  Nuevo saldo: $5,050.00

✓ Ingreso 4 registrado:
  Tipo: Bonificación
  Monto: $1,000.00
  Nuevo saldo: $6,050.00

══════════════════════════════════════════════════════════════════════
ESTADÍSTICAS DE INGRESOS
══════════════════════════════════════════════════════════════════════

Total de ingresos registrados: 4
Total acumulado: $5,550.00
Promedio mensual: $1,387.50
Tendencia: Ascendente (↑)

--- INGRESOS POR CATEGORÍA ---
  Salario              : $  3,500.00
  Bonificación         : $  1,000.00
  Freelance            : $    800.00
  Inversiones          : $    250.00
  TOTAL                : $  5,550.00

--- INGRESOS EXTREMOS ---
Ingreso mayor: $3,500.00 - Salario mensual - Marzo
Ingreso menor: $250.00 - Dividendos de acciones
Categoría principal: Salario

╔═════════════════════════════════════════════════════════════╗
║         REPORTE DETALLADO DE INGRESOS DE CUENTA             ║
╚═════════════════════════════════════════════════════════════╝

Cuenta: ACC-2024-001
Tipo: Ahorros
Saldo actual: $6,050.00
═════════════════════════════════════════════════════════════

--- RESUMEN GENERAL ---
Total de ingresos:      $5,550.00
Cantidad de ingresos:   4
Ingreso promedio:       $1,387.50
Promedio mensual:       $1,387.50
Tendencia:              Ascendente (↑)

... más detalles ...

✓ Demostración completada exitosamente
```

---

## 🎯 Resumen de Nuevas Clases

| Clase | Función |
|-------|---------|
| `GestorIngresos` | Gestión de datos de ingresos |
| `ReporteIngresos` | Generación de reportes |
| `InterfazIngresos` | Interfaz interactiva |
| `EjemploIngresos` | Demostración automática |

---

## 📚 Documentación Completa

Para más detalles, ver:
- `FUNCIONALIDAD_INGRESOS.md` - Guía completa
- `GUIA_USO.md` - Uso general del sistema
- `README.md` - Información del proyecto

---

## ✅ Checklist: Verificar que funciona

- [ ] Ejecutar `mvn clean compile`
- [ ] Ejecutar demostración: `mvn exec:java -Dexec.mainClass="com.finanzas.EjemploIngresos"`
- [ ] Verificar mensajes de éxito en consola
- [ ] Ejecutar interfaz interactiva: `mvn exec:java -Dexec.mainClass="com.finanzas.Main"`
- [ ] Crear usuario
- [ ] Crear cuenta
- [ ] Acceder a "Gestionar ingresos"
- [ ] Registrar 2-3 ingresos
- [ ] Ver reporte completo
- [ ] Verificar datos en reportes

¡Listo! ✨
