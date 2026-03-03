# ⚡ INICIO RÁPIDO

## 🎯 Lo Más Importante: Ingresar Gastos

Se ha implementado una funcionalidad completa para ingresar, registrar y gestionar gastos en el Sistema de Finanzas.

---

## 🚀 5 PASOS PARA EMPEZAR

### PASO 1: Abre Terminal en la carpeta del proyecto
```
cd c:\Users\sebas\OneDrive\SENA\2\Front\SistemeFinanzasJava
```

### PASO 2: OPCIÓN A - Script Windows (Más Fácil) 🪟
```
run.bat
```
Luego selecciona opción **2** o **6** para ejecutar la aplicación.

### PASO 2: OPCIÓN B - Maven en Terminal
```bash
mvn clean compile exec:java -Dexec.mainClass="com.finanzas.Main"
```

### PASO 3: Registra un Usuario
```
1. Selecciona "Registrar nuevo usuario"
Nombre: Tu nombre
Email: tumail@example.com
Contraseña: 123456
```

### PASO 4: Crea una Cuenta Bancaria
```
1. Selecciona "Crear nueva cuenta"
Número: 123456789
Tipo: Ahorros
Saldo inicial: 5000
```

### PASO 5: Ingresa un Gasto ✨
```
1. Selecciona "Ingresar gasto"
2. Selecciona tu cuenta
3. Descripción: "Compra en supermercado"
4. Monto: 150
5. Categoría: 1 (Alimentación)

✓ ¡Gasto registrado!
```

---

## 📊 VER REPORTE

```
1. Selecciona "Ver reporte de gastos"
2. Visualiza:
   - Ingresos por categoría
   - Gastos por categoría
   - Resumen general
```

---

## 📁 ESTRUCTURA DE ARCHIVOS CLAVE

```
SistemeFinanzasJava/
├── src/main/java/com/finanzas/
│   ├── Main.java                      ← Ejecutar esto
│   ├── InterfazConsola.java          ← Interfaz interactiva (NUEVA)
│   ├── ReporteFinanzas.java          ← Reportes (NUEVA)
│   ├── EjemploUsoDemostración.java   ← Demo automática (NUEVA)
│   ├── GestorFinanzas.java           ← Lógica del sistema
│   ├── Usuario.java                  ← Modelo usuario
│   ├── Cuenta.java                   ← Modelo cuenta
│   ├── Transaccion.java              ← Modelo transacción
│   └── Categoria.java                ← Modelo categoría
│
├── GUIA_USO.md                        ← Guía detallada de uso
├── CAMBIOS_IMPLEMENTADOS.md           ← Qué cambió
├── run.bat                            ← Script Windows
├── run.sh                             ← Script Linux/Mac
└── README.md                          ← Documentación general
```

---

## 🔥 COMANDOS ÚTILES

### Ejecutar la Aplicación
```bash
# Compilar y ejecutar
mvn clean compile exec:java -Dexec.mainClass="com.finanzas.Main"

# Solo ejecutar (sin compilar)
mvn exec:java -Dexec.mainClass="com.finanzas.Main"
```

### Ver Demostración Automática
```bash
mvn exec:java -Dexec.mainClass="com.finanzas.EjemploUsoDemostración"
```

### Ejecutar Pruebas
```bash
mvn test
```

### Crear JAR Ejecutable
```bash
mvn package
java -jar target/sistema-finanzas-1.0.0.jar
```

---

## 💡 EJEMPLO RÁPIDO DE INGRESO DE GASTO

```java
GestorFinanzas gestor = new GestorFinanzas();
Usuario usuario = gestor.crearUsuario("Maria", "maria@mail.com", "123");
Cuenta cuenta = gestor.crearCuenta(usuario, "123456", "Ahorros", 1000);

// INGRESAR UN GASTO DE $150 EN ALIMENTACIÓN
Transaccion gasto = gestor.registrarTransaccion(
    cuenta,
    "Supermercado",
    150.0,
    Transaccion.TipoTransaccion.EGRESO,  // ← EGRESO = GASTO
    gestor.obtenerCategoria("Alimentación")
);

System.out.println("Gasto registrado: $" + gasto.getMonto());
System.out.println("Nuevo saldo: $" + cuenta.obtenerBalance()); // $850
```

---

## 🎓 CATEGORÍAS DISPONIBLES

1. **Alimentación** - Comida y bebidas
2. **Transporte** - Gasolina, transporte público
3. **Utilidades** - Servicios (agua, luz, internet)
4. **Entretenimiento** - Películas, juegos, diversión
5. **Salario** - Ingresos por trabajo

---

## ❓ PROBLEMAS COMUNES

### "Maven no reconocido"
**Solución:** Instala Maven o asegúrate que está en tu PATH
- Descarga: https://maven.apache.org/download.cgi

### "Puerto en uso"
Intenta cerrar otras aplicaciones que uses ese puerto, o cambia el puerto (si aplica)

### "Error de compilación"
```bash
# Limpia y compila de nuevo
mvn clean compile
```

### "No aparece el menú"
Asegúrate de estar en la carpeta correcta:
```bash
cd c:\Users\sebas\OneDrive\SENA\2\Front\SistemeFinanzasJava
```

---

## 📚 DOCUMENTACIÓN

- **GUIA_USO.md** - Guía completa y detallada
- **CAMBIOS_IMPLEMENTADOS.md** - Todos los cambios realizados
- **README.md** - Documentación del proyecto
- **Este archivo** - Inicio rápido

---

## ✨ FUNCIONALIDADES PRINCIPALES

✅ **Ingresar Gastos** ← PRINCIPAL  
✅ **Ingresar Ingresos**  
✅ **Ver Todas las Cuentas**  
✅ **Historial de Transacciones**  
✅ **Reportes por Categoría**  
✅ **Validación de Saldo**  
✅ **Múltiples Usuarios**  

---

## 🎯 PRÓXIMOS PASOS

1. **Ejecuta el programa**: `run.bat` o Maven
2. **Crea un usuario**
3. **Crea una cuenta**
4. **Ingresa algunos gastos**
5. **Ve los reportes**
6. **¡Explora todas las funcionalidades!**

---

¡**Ahora estás listo para usar el Sistema de Finanzas!** 🎉

**¿Preguntas?** Ver **GUIA_USO.md** o **CAMBIOS_IMPLEMENTADOS.md**
