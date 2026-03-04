package com.finanzas;

/**
 * Demostración completa de la funcionalidad de ingresos
 */
public class EjemploIngresos {

    /**
     * Demuestra el uso del GestorIngresos y ReporteIngresos
     */
    public static void demostracionIngresos() {
        System.out.println("╔════════════════════════════════════════════════════════════════════╗");
        System.out.println("║           DEMOSTRACIÓN: SISTEMA DE GESTIÓN DE INGRESOS             ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝");

        // 1. Crear gestor de ingresos y usuario
        GestorIngresos gestorIngresos = new GestorIngresos();
        GestorFinanzas gestorFinanzas = new GestorFinanzas();
        
        Usuario usuario = gestorFinanzas.crearUsuario("Marina López", "marina@mail.com", "pass123");
        Cuenta cuenta = gestorFinanzas.crearCuenta(usuario, "ACC-2024-001", "Ahorros", 500.0);

        System.out.println("\n✓ Usuario creado: " + usuario.getNombre());
        System.out.println("✓ Cuenta creada: " + cuenta.getNumero() + " - Saldo inicial: $" + 
            String.format("%.2f", cuenta.getSaldo()));

        // 2. Registrar ingresos de diferentes tipos
        System.out.println("\n" + "═".repeat(70));
        System.out.println("REGISTRANDO INGRESOS");
        System.out.println("═".repeat(70));

        // Ingreso 1: Salario
        Categoria salario = new Categoria(1, "Salario", "Ingresos por trabajo");
        Transaccion ingreso1 = gestorIngresos.registrarIngreso(
                cuenta,
                "Salario mensual - Marzo",
                3500.0,
                salario
        );
        System.out.println("\n✓ Ingreso 1 registrado:");
        System.out.println("  Tipo: Salario");
        System.out.println("  Monto: $" + String.format("%.2f", ingreso1.getMonto()));
        System.out.println("  Nuevo saldo: $" + String.format("%.2f", cuenta.obtenerBalance()));

        // Ingreso 2: Freelance
        Categoria freelance = new Categoria(2, "Freelance", "Trabajo independiente");
        Transaccion ingreso2 = gestorIngresos.registrarIngreso(
                cuenta,
                "Proyecto freelance - Sitio web",
                800.0,
                freelance
        );
        System.out.println("\n✓ Ingreso 2 registrado:");
        System.out.println("  Tipo: Freelance");
        System.out.println("  Monto: $" + String.format("%.2f", ingreso2.getMonto()));
        System.out.println("  Nuevo saldo: $" + String.format("%.2f", cuenta.obtenerBalance()));

        // Ingreso 3: Inversiones
        Categoria inversiones = new Categoria(3, "Inversiones", "Dividendos e intereses");
        Transaccion ingreso3 = gestorIngresos.registrarIngreso(
                cuenta,
                "Dividendos de acciones",
                250.0,
                inversiones
        );
        System.out.println("\n✓ Ingreso 3 registrado:");
        System.out.println("  Tipo: Inversiones");
        System.out.println("  Monto: $" + String.format("%.2f", ingreso3.getMonto()));
        System.out.println("  Nuevo saldo: $" + String.format("%.2f", cuenta.obtenerBalance()));

        // Ingreso 4: Bonificación
        Categoria bonificacion = new Categoria(4, "Bonificación", "Bono adicional");
        Transaccion ingreso4 = gestorIngresos.registrarIngreso(
                cuenta,
                "Bonificación de desempeño",
                1000.0,
                bonificacion
        );
        System.out.println("\n✓ Ingreso 4 registrado:");
        System.out.println("  Tipo: Bonificación");
        System.out.println("  Monto: $" + String.format("%.2f", ingreso4.getMonto()));
        System.out.println("  Nuevo saldo: $" + String.format("%.2f", cuenta.obtenerBalance()));

        // 3. Mostrar estadísticas
        System.out.println("\n" + "═".repeat(70));
        System.out.println("ESTADÍSTICAS DE INGRESOS");
        System.out.println("═".repeat(70));

        System.out.println("\nTotal de ingresos registrados: " + gestorIngresos.obtenerTotalIngresoRegistrados());
        System.out.println("Total acumulado: $" + String.format("%.2f", gestorIngresos.obtenerTotalIngresos()));
        System.out.println("Promedio mensual: $" + String.format("%.2f", gestorIngresos.obtenerPromedioMensual()));
        System.out.println("Tendencia: " + gestorIngresos.calcularTendencia());

        // 4. Ingresos por categoría
        System.out.println("\n--- INGRESOS POR CATEGORÍA ---");
        var ingresosPorCat = gestorIngresos.obtenerIngresosPorCategoria();
        double totalIngresos = 0;
        for (var entry : ingresosPorCat.entrySet()) {
            System.out.println(String.format("  %-20s: $%10.2f", entry.getKey(), entry.getValue()));
            totalIngresos += entry.getValue();
        }
        System.out.println(String.format("  %-20s: $%10.2f", "TOTAL", totalIngresos));

        // 5. Ingresos mayor y menor
        System.out.println("\n--- INGRESOS EXTREMOS ---");
        Transaccion mayor = gestorIngresos.obtenerIngresoMayor();
        Transaccion menor = gestorIngresos.obtenerIngresoMenor();
        
        if (mayor != null) {
            System.out.println(String.format("Ingreso mayor: $%.2f - %s", 
                mayor.getMonto(), mayor.getDescripcion()));
        }
        if (menor != null) {
            System.out.println(String.format("Ingreso menor: $%.2f - %s", 
                menor.getMonto(), menor.getDescripcion()));
        }
        System.out.println("Categoría principal: " + gestorIngresos.obtenerCategoriaMayorIngreso());

        // 6. Mostrar reporte completo
        System.out.println("\n" + "═".repeat(70));
        System.out.println("REPORTE COMPLETO DE INGRESOS");
        System.out.println("═".repeat(70));
        
        ReporteIngresos reporte = new ReporteIngresos(cuenta, gestorIngresos);
        reporte.mostrarReporteCompleto();

        // 7. Proyección de ingresos
        System.out.println("\n" + "═".repeat(70));
        System.out.println("PROYECCIÓN DE INGRESOS");
        System.out.println("═".repeat(70));
        reporte.mostrarProyeccion(6);

        System.out.println("\n✓ Demostración completada exitosamente");
    }

    /**
     * Demuestra el manejo de errores
     */
    public static void demostracionErrores() {
        System.out.println("\n" + "═".repeat(70));
        System.out.println("DEMOSTRACIÓN: VALIDACIONES Y ERRORES");
        System.out.println("═".repeat(70));

        GestorIngresos gestor = new GestorIngresos();
        GestorFinanzas gestorFin = new GestorFinanzas();
        Usuario usuario = gestorFin.crearUsuario("Test User", "test@mail.com", "pass");
        Cuenta cuenta = gestorFin.crearCuenta(usuario, "TEST-001", "Ahorros", 100);

        Categoria salario = new Categoria(1, "Salario", "Ingreso");

        // Intento 1: Monto negativo
        System.out.println("\nIntento 1: Registrar ingreso con monto negativo");
        try {
            gestorIngresos.registrarIngreso(cuenta, "Ingreso negativo", -500, salario);
            System.out.println("✗ Debería haber lanzado error");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Error capturado: " + e.getMessage());
        }

        // Intento 2: Monto cero
        System.out.println("\nIntento 2: Registrar ingreso con monto cero");
        try {
            gestorIngresos.registrarIngreso(cuenta, "Ingreso cero", 0, salario);
            System.out.println("✗ Debería haber lanzado error");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Error capturado: " + e.getMessage());
        }

        // Intento 3: Ingreso válido
        System.out.println("\nIntento 3: Registrar ingreso válido");
        try {
            gestorIngresos.registrarIngreso(cuenta, "Ingreso válido", 500, salario);
            System.out.println("✓ Ingreso registrado correctamente");
            System.out.println("  Saldo actual: $" + String.format("%.2f", cuenta.obtenerBalance()));
        } catch (IllegalArgumentException e) {
            System.out.println("✗ Error inesperado: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        demostracionIngresos();
        demostracionErrores();
        
        System.out.println("\n╔════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                    FIN DE LA DEMOSTRACIÓN                          ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝");
    }
}
