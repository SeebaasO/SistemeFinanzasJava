package com.finanzas;

/**
 * Clase de ejemplo que demuestra cómo usar la funcionalidad de ingresar gastos
 * Esta clase no se ejecuta automáticamente, es solo una referencia de uso
 */
public class EjemploUsoDemostración {

    /**
     * Ejemplo de cómo usar el sistema de forma programática
     */
    public static void ejemploUsoDirecto() {
        // Crear el gestor de finanzas
        GestorFinanzas gestor = new GestorFinanzas();

        // Crear un usuario
        Usuario usuario = gestor.crearUsuario("Carlos Martínez", "carlos@example.com", "password123");
        System.out.println("✓ Usuario creado: " + usuario.getNombre());

        // Crear una cuenta para el usuario
        Cuenta cuenta = gestor.crearCuenta(usuario, "ACC-001-2024", "Ahorros", 5000.0);
        System.out.println("✓ Cuenta creada: " + cuenta.getNumero() + " - Saldo: $" + cuenta.getSaldo());

        // ========== INGRESAR INGRESOS ==========
        System.out.println("\n======= REGISTRANDO INGRESOS =======");
        
        // Ingreso de salario
        Transaccion salario = gestor.registrarTransaccion(
                cuenta,
                "Salario mensual - Marzo 2024",
                3000.0,
                Transaccion.TipoTransaccion.INGRESO,
                gestor.obtenerCategoria("Salario")
        );
        System.out.println("✓ Ingreso registrado: " + salario.getDescripcion());
        System.out.println("  Monto: $" + salario.getMonto());
        System.out.println("  Saldo actual: $" + cuenta.obtenerBalance());

        // ========== INGRESAR GASTOS ==========
        System.out.println("\n======= REGISTRANDO GASTOS =======");
        
        // Gasto 1: Alimentación
        Transaccion gasto1 = gestor.registrarTransaccion(
                cuenta,
                "Compra en supermercado",
                150.0,
                Transaccion.TipoTransaccion.EGRESO,
                gestor.obtenerCategoria("Alimentación")
        );
        System.out.println("✓ Gasto registrado: " + gasto1.getDescripcion());
        System.out.println("  Categoría: " + gasto1.getCategoria().getNombre());
        System.out.println("  Monto: -$" + gasto1.getMonto());
        System.out.println("  Saldo actual: $" + cuenta.obtenerBalance());

        // Gasto 2: Transporte
        Transaccion gasto2 = gestor.registrarTransaccion(
                cuenta,
                "Gasolina/Combustible",
                80.0,
                Transaccion.TipoTransaccion.EGRESO,
                gestor.obtenerCategoria("Transporte")
        );
        System.out.println("\n✓ Gasto registrado: " + gasto2.getDescripcion());
        System.out.println("  Categoría: " + gasto2.getCategoria().getNombre());
        System.out.println("  Monto: -$" + gasto2.getMonto());
        System.out.println("  Saldo actual: $" + cuenta.obtenerBalance());

        // Gasto 3: Utilidades
        Transaccion gasto3 = gestor.registrarTransaccion(
                cuenta,
                "Pago de servicios (agua, luz, internet)",
                200.0,
                Transaccion.TipoTransaccion.EGRESO,
                gestor.obtenerCategoria("Utilidades")
        );
        System.out.println("\n✓ Gasto registrado: " + gasto3.getDescripcion());
        System.out.println("  Categoría: " + gasto3.getCategoria().getNombre());
        System.out.println("  Monto: -$" + gasto3.getMonto());
        System.out.println("  Saldo actual: $" + cuenta.obtenerBalance());

        // Gasto 4: Entretenimiento
        Transaccion gasto4 = gestor.registrarTransaccion(
                cuenta,
                "Película en cine y palomitas",
                35.0,
                Transaccion.TipoTransaccion.EGRESO,
                gestor.obtenerCategoria("Entretenimiento")
        );
        System.out.println("\n✓ Gasto registrado: " + gasto4.getDescripcion());
        System.out.println("  Categoría: " + gasto4.getCategoria().getNombre());
        System.out.println("  Monto: -$" + gasto4.getMonto());
        System.out.println("  Saldo actual: $" + cuenta.obtenerBalance());

        // ========== VISTA DEL HISTORIAL ==========
        System.out.println("\n======= HISTORIAL DE TRANSACCIONES =======");
        System.out.println(String.format("%-40s | %-15s | %-10s", "Descripción", "Categoría", "Monto"));
        System.out.println("=".repeat(75));
        
        for (Transaccion t : cuenta.getTransacciones()) {
            String tipo = t.getTipo() == Transaccion.TipoTransaccion.INGRESO ? "+" : "-";
            String monto = tipo + "$" + String.format("%.2f", t.getMonto());
            System.out.println(String.format("%-40s | %-15s | %10s", 
                    t.getDescripcion(), 
                    t.getCategoria().getNombre(), 
                    monto));
        }
        
        System.out.println("=".repeat(75));
        System.out.println(String.format("%-40s | %-15s | %10s", "SALDO ACTUAL", "", 
                "$" + String.format("%.2f", cuenta.obtenerBalance())));

        // ========== REPORTE DE FINANZAS ==========
        System.out.println("\n======= REPORTE DE FINANZAS =======");
        ReporteFinanzas reporte = new ReporteFinanzas(cuenta);
        reporte.mostrarReporte();

        // ========== ANÁLISIS ADICIONAL ==========
        System.out.println("\n======= ANÁLISIS POR CATEGORÍA =======");
        System.out.println("Gastos en Alimentación: $" + String.format("%.2f", reporte.obtenerGastosEnCategoria("Alimentación")));
        System.out.println("Gastos en Transporte: $" + String.format("%.2f", reporte.obtenerGastosEnCategoria("Transporte")));
        System.out.println("Gastos en Utilidades: $" + String.format("%.2f", reporte.obtenerGastosEnCategoria("Utilidades")));
        System.out.println("Gastos en Entretenimiento: $" + String.format("%.2f", reporte.obtenerGastosEnCategoria("Entretenimiento")));
    }

    /**
     * Ejemplo de intento de gasto que excede el saldo disponible
     */
    public static void ejemploEgresoSaldoInsuficiente() {
        System.out.println("\n======= EJEMPLO: SALDO INSUFICIENTE =======");
        
        GestorFinanzas gestor = new GestorFinanzas();
        Usuario usuario = gestor.crearUsuario("Ana López", "ana@example.com", "pass123");
        Cuenta cuenta = gestor.crearCuenta(usuario, "ACC-002-2024", "Ahorros", 100.0);

        System.out.println("Saldo inicial: $" + cuenta.getSaldo());
        
        try {
            // Intentar sacar más dinero del que hay disponible
            Transaccion gasto = gestor.registrarTransaccion(
                    cuenta,
                    "Compra cara",
                    500.0,
                    Transaccion.TipoTransaccion.EGRESO,
                    gestor.obtenerCategoria("Alimentación")
            );
        } catch (IllegalArgumentException e) {
            System.out.println("✗ Error: " + e.getMessage());
            System.out.println("Saldo disponible insuficiente para realizar esta transacción.");
        }

        System.out.println("Saldo actual: $" + cuenta.getSaldo());
    }

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════════╗");
        System.out.println("║         DEMOSTRACIÓN: SISTEMA DE INGRESOS Y GASTOS                   ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝");
        
        ejemploUsoDirecto();
        ejemploEgresoSaldoInsuficiente();
        
        System.out.println("\n✓ Demostración completada exitosamente");
        System.out.println("\nNota: Para usar la interfaz interactiva por consola, ejecuta la clase Main directamente");
    }
}
