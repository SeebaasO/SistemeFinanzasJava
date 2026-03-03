# GUÍA DE USO - Sistema de Ingresos y Gastos

## 🎯 Funcionalidad Implementada: Ingresar Gastos

Se ha implementado una funcionalidad completa para registrar y gestionar ingresos y gastos de forma interactiva.

---

## 📋 Características Principales

### ✨ Ingreso de Gastos (Egresos)
- Registra gastos en tus cuentas bancarias
- Valida automáticamente que tengas saldo suficiente
- Categoriza cada gasto automáticamente
- Mantiene un historial completo de transacciones

### 💰 Ingreso de Ingresos
- Registra ingresos en tus cuentas
- Suma al saldo disponible
- Categoriza los ingresos (Salario, etc.)

### 📊 Reportes y Análisis
- Visualiza gastos por categoría
- Compara ingresos vs gastos
- Consulta historial de transacciones
- Análisis de tendencias de gasto

---

## 🚀 Cómo Ejecutar

### Opción 1: Interfaz Interactiva (Recomendada)

```bash
cd c:\Users\sebas\OneDrive\SENA\2\Front\SistemeFinanzasJava
mvn clean compile
mvn exec:java -Dexec.mainClass="com.finanzas.Main"
```

**Pasos en la interfaz:**
1. Selecciona "Registrar nuevo usuario" o "Iniciar sesión"
2. Selecciona "Ingresar gasto" o "Ingresar ingreso"
3. Completa los formularios interactivos
4. Visualiza reportes en tiempo real

---

### Opción 2: Demostración Automática

```bash
mvn exec:java -Dexec.mainClass="com.finanzas.EjemploUsoDemostración"
```

Ejecuta una demostración completa que:
- Crea un usuario automáticamente
- Registra varios ingresos y gastos
- Muestra reportes
- Valida comportamientos del sistema

---

## 📱 Flujo de Uso Interactivo

### 1️⃣ Primer Acceso

```
SISTEMA DE FINANZAS
1. Registrar nuevo usuario
2. Iniciar sesión
3. Salir

→ Selecciona 1 para crear tu cuenta
```

**Ingresa:**
- Tu nombre completo
- Email (para iniciar sesión)
- Contraseña

### 2️⃣ Crear Cuenta Bancaria

```
MENÚ USUARIO
2. Crear nueva cuenta

→ Ingresa:
  - Número de cuenta (ej: 123456789)
  - Tipo (Ahorros, Corriente, etc.)
  - Saldo inicial ($)
```

### 3️⃣ Ingresar un Gasto 💸

```
MENÚ USUARIO
3. Ingresar gasto

→ Completa:
  1. Selecciona la cuenta de origen
  2. Descripción del gasto (ej: "Supermercado")
  3. Monto del gasto ($)
  4. Categoría:
     1. Alimentación
     2. Transporte
     3. Utilidades
     4. Entretenimiento
     5. Salario
```

**Validación Automática:**
- Si tienes saldo suficiente → Se registra el gasto
- Si saldo es insuficiente → Se muestra error

**Resultado:**
```
✓ Gasto registrado exitosamente
Nuevo saldo: $4,850.00
```

### 4️⃣ Ingresar un Ingreso 💵

```
MENÚ USUARIO
4. Ingresar ingreso

→ Completa:
  1. Selecciona la cuenta de destino
  2. Descripción (ej: "Salario mensual")
  3. Monto ($)
  4. Categoría (generalmente "Salario")
```

**Resultado:**
```
✓ Ingreso registrado exitosamente
Nuevo saldo: $7,500.00
```

### 5️⃣ Ver Historial de Transacciones 📜

```
MENÚ USUARIO
5. Ver transacciones

→ Visualiza:
  - Descripción del gasto/ingreso
  - Tipo (INGRESO/EGRESO)
  - Monto
  - Categoría
  - Saldo actual
```

### 6️⃣ Ver Reportes 📊

```
MENÚ USUARIO
6. Ver reporte de gastos

→ Se muestra:
  ✓ INGRESOS POR CATEGORÍA
    - Salario: $3,000.00
    TOTAL: $3,000.00
  
  ✓ GASTOS POR CATEGORÍA
    - Alimentación: $150.00
    - Transporte: $80.00
    - Utilidades: $200.00
    - Entretenimiento: $35.00
    TOTAL: $465.00
  
  ✓ RESUMEN GENERAL
    - Total de ingresos: $3,000.00
    - Total de gastos: $465.00
    - Diferencia: $2,535.00
```

---

## 💻 Uso Programático

Si prefieres usar el sistema desde código Java:

```java
import com.finanzas.*;

public class MiAplicacion {
    public static void main(String[] args) {
        // Crear gestor
        GestorFinanzas gestor = new GestorFinanzas();
        
        // Crear usuario
        Usuario usuario = gestor.crearUsuario("Juan", "juan@mail.com", "pass");
        
        // Crear cuenta
        Cuenta cuenta = gestor.crearCuenta(usuario, "123456", "Ahorros", 1000.0);
        
        // REGISTRAR GASTO
        Transaccion gasto = gestor.registrarTransaccion(
            cuenta,
            "Compra en supermercado",
            150.0,
            Transaccion.TipoTransaccion.EGRESO,  // ← EGRESO = GASTO
            gestor.obtenerCategoria("Alimentación")
        );
        
        System.out.println("Gasto registrado: " + gasto.getDescripcion());
        System.out.println("Saldo: $" + cuenta.obtenerBalance());
        
        // REGISTRAR INGRESO
        Transaccion ingreso = gestor.registrarTransaccion(
            cuenta,
            "Salario mensual",
            2500.0,
            Transaccion.TipoTransaccion.INGRESO,  // ← INGRESO = GANANCIA
            gestor.obtenerCategoria("Salario")
        );
        
        System.out.println("Ingreso registrado: " + ingreso.getDescripcion());
        System.out.println("Saldo: $" + cuenta.obtenerBalance());
        
        // VER REPORTE
        ReporteFinanzas reporte = new ReporteFinanzas(cuenta);
        reporte.mostrarReporte();
    }
}
```

---

## 🔍 Validaciones Implementadas

### ✅ Validación de Saldo
```
Si intentas gastar $500 pero solo tienes $300:
✗ Error: Saldo insuficiente
```

### ✅ Validación de Datos
- Email requerido para iniciar sesión
- Monto debe ser número válido
- Categoría debe existir

### ✅ Integridad de Datos
- Los gastos nunca dejan saldo negativo
- Los ingresos se agregan correctamente
- El historial se mantiene sincronizado

---

## 📊 Categorías Disponibles

El sistema cuenta con 5 categorías predefinidas:

| Categoría | Descripción |
|-----------|-------------|
| 🍕 Alimentación | Comida y bebidas |
| 🚗 Transporte | Gasolina, transporte público |
| 💡 Utilidades | Servicios públicos (agua, luz, internet) |
| 🎬 Entretenimiento | Películas, juegos, diversión |
| 💼 Salario | Ingresos por trabajo |

---

## 🐛 Resolución de Problemas

### Problema: "Usuario no encontrado"
**Solución:** Verifica el email exacto. Las mayúsculas/minúsculas no importan pero el email debe coincidir.

### Problema: "Saldo insuficiente"
**Solución:** Confirma tu saldo con "Ver cuentas" antes de ingresar gastos.

### Problema: "Opción no válida"
**Solución:** Ingresa solo números correspondientes a las opciones mostradas.

### Problema: La aplicación cierra
**Solución:** En Windows, ejecuta desde terminal con: `mvn exec:java -Dexec.mainClass="com.finanzas.Main"`

---

## 🎓 Aprendizaje y Extensión

Este sistema implementa conceptos POO:

- **Encapsulación:** Datos privados con getters/setters
- **Herencia:** Estructura de clases (extensible)
- **Abstracción:** Interfaz clara vs. detalles internos
- **Polimorfismo:** Tipos de transacciones (Enums)

---

## 📝 Ejemplo Completo de Sesión

```
1. Registrar usuario:
   Nombre: María Cruz
   Email: maria@mail.com
   Pass: 12345

2. Crear cuenta:
   Número: ACC-001
   Tipo: Ahorros
   Saldo: 5000

3. Ingresar gastos:
   - Supermercado: $200 (Alimentación)
   - Gasolina: $75 (Transporte)
   - Netflix: $15 (Entretenimiento)

4. Ingresar ingreso:
   - Freelance: $500 (Salario)

5. Ver reporte:
   Ingresos: $500
   Gastos: $290
   Ahorro: $210
```

---

## 🔄 Próximas Mejoras

- 🗄️ Guardar datos en base de datos
- 📈 Gráficos de gastos
- 📧 Alertas de gasto excesivo
- 📱 Aplicación web
- 🔐 Contraseñas encriptadas

---

¡Disfruta usando el Sistema de Finanzas! 💰
