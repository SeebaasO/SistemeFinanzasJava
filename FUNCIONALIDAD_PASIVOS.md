# Funcionalidad de Pasivos (Deudas)

## Descripción

El sistema ahora incluye un módulo simple para registrar y gestionar pasivos (deudas u obligaciones financieras). Permite a los usuarios llevar un registro de sus deudas y marcarlas como pagadas.

## Clases Implementadas

### Pasivo.java
Modelo simple que representa una deuda:
- **Atributos**: ID, descripción, monto, acreedor, fecha de creación, estado (pagado/pendiente)
- **Métodos**: getters, setters, toString()

### GestorPasivos.java
Gestor de pasivos con funcionalidades básicas:
- `registrarPasivo()` - Registra una nueva deuda
- `obtenerTotalPasivos()` - Suma del monto de deudas pendientes
- `pagarPasivo()` - Marca una deuda como pagada
- `obtenerPasivosPendientes()` - Lista deudas sin pagar
- `obtenerTodosPasivos()` - Lista todas las deudas (pagadas y pendientes)
- `obtenerCantidadPasivos()` - Cantidad de deudas pendientes

## Integración en InterfazConsola

Se agregó la opción **8. Gestionar pasivos (Deudas)** en el menú principal con un submenú que permite:

1. **Registrar nueva deuda** - Ingresa descripción, acreedor y monto
2. **Ver deudas pendientes** - Lista todas las deudas no pagadas
3. **Marcar deuda como pagada** - Busca por ID y cambia estado
4. **Ver total de deudas** - Muestra cantidad y monto total adeudado

## Ejemplo de Uso

```java
GestorPasivos gestor = new GestorPasivos();

// Registrar deuda
Pasivo deuda = gestor.registrarPasivo("Préstamo", 5000, "Banco ABC");

// Ver total
System.out.println(gestor.obtenerTotalPasivos()); // 5000.0

// Pagar deuda
gestor.pagarPasivo(deuda.getId());

// Ver actualizado
System.out.println(gestor.obtenerTotalPasivos()); // 0.0
```

## Ejecutar Demo

```bash
mvn compile exec:java -Dexec.mainClass="com.finanzas.EjemploPasivos"
```

## Archivos Nuevos

- `Pasivo.java` - Modelo de deuda
- `GestorPasivos.java` - Gestor de pasivos
- `EjemploPasivos.java` - Demostración simple
- Integración en `InterfazConsola.java` - 5 nuevos métodos para manejo de pasivos
