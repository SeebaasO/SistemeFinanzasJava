# Funcionalidad de Activos (Bienes)

## Descripción

Módulo simple para registrar y gestionar activos (bienes con valor). Permite registrar activos, verlos, venderlos (marcar como vendidos) y consultar el valor total disponible.

## Clases
- `Activo.java`: Modelo con id, nombre, valor, fecha y estado (vendido/activo)
- `GestorActivos.java`: Gestor con métodos: `registrarActivo`, `obtenerActivosDisponibles`, `venderActivo`, `obtenerValorTotal`, `cantidadActivos`
- `EjemploActivos.java`: Demo rápido

## Integración
Se añadió una opción en la interfaz: "Gestionar activos (Bienes)" que abre un submenú con las acciones principales.

## Ejecución demo
```bash
mvn compile exec:java -Dexec.mainClass="com.finanzas.EjemploActivos"
```
