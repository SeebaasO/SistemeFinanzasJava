package com.finanzas;

import java.util.Scanner;

/**
 * Interfaz especializada para gestionar ingresos de forma interactiva
 */
public class InterfazIngresos {
    private GestorIngresos gestorIngresos;
    private Scanner scanner;
    private Cuenta cuentaActual;

    /**
     * Constructor de la interfaz de ingresos
     */
    public InterfazIngresos(GestorIngresos gestorIngresos) {
        this.gestorIngresos = gestorIngresos;
        this.scanner = new Scanner(System.in);
        this.cuentaActual = null;
    }

    /**
     * Muestra el menú de ingresos
     */
    public void mostrarMenuIngresos(Usuario usuarioActual) {
        boolean salir = false;
        while (!salir) {
            mostrarMenuPrincipal();
            int opcion = obtenerOpcion();

            switch (opcion) {
                case 1:
                    registrarNuevoIngreso(usuarioActual);
                    break;
                case 2:
                    verReporteCompleto(usuarioActual);
                    break;
                case 3:
                    verResumenIngresos(usuarioActual);
                    break;
                case 4:
                    verIngresosPorCategoria(usuarioActual);
                    break;
                case 5:
                    verProyeccion(usuarioActual);
                    break;
                case 6:
                    salir = true;
                    break;
                default:
                    System.out.println("✗ Opción no válida.");
            }
        }
    }

    /**
     * Muestra el menú principal de ingresos
     */
    private void mostrarMenuPrincipal() {
        System.out.println("\n╔═════════════════════════════════════════╗");
        System.out.println("║        MENÚ DE INGRESOS                 ║");
        System.out.println("╚═════════════════════════════════════════╝");
        System.out.println("1. Registrar nuevo ingreso");
        System.out.println("2. Ver reporte completo");
        System.out.println("3. Ver resumen de ingresos");
        System.out.println("4. Ver ingresos por categoría");
        System.out.println("5. Ver proyección de ingresos");
        System.out.println("6. Volver al menú anterior");
        System.out.print("\nOpción: ");
    }

    /**
     * Registra un nuevo ingreso
     */
    private void registrarNuevoIngreso(Usuario usuarioActual) {
        if (usuarioActual.getCuentas().isEmpty()) {
            System.out.println("\n✗ No tienes cuentas registradas.");
            return;
        }

        System.out.println("\n========== REGISTRAR NUEVO INGRESO ==========");
        
        // Seleccionar cuenta
        Cuenta cuenta = seleccionarCuenta(usuarioActual);
        if (cuenta == null) return;

        // Ingresar descripción
        System.out.print("Descripción del ingreso: ");
        String descripcion = scanner.nextLine();

        // Ingresar monto
        System.out.print("Monto: $");
        double monto = obtenerMoneda();
        
        if (monto <= 0) {
            System.out.println("✗ El monto debe ser positivo.");
            return;
        }

        // Seleccionar categoría
        System.out.println("\nCategorías disponibles para ingresos:");
        System.out.println("1. Salario");
        System.out.println("2. Freelance");
        System.out.println("3. Inversiones");
        System.out.println("4. Bonificación");
        System.out.println("5. Otro");
        System.out.print("Selecciona categoría (número): ");
        
        int opcionCategoria = obtenerOpcion();
        String nombreCategoria = obtenerNombreCategoria(opcionCategoria);

        // Crear categoría
        Categoria categoria = new Categoria(opcionCategoria, nombreCategoria, 
                "Categoría de ingreso: " + nombreCategoria);

        try {
            Transaccion ingreso = gestorIngresos.registrarIngreso(cuenta, descripcion, monto, categoria);
            System.out.println("\n✓ Ingreso registrado exitosamente");
            System.out.println("  Monto: $" + String.format("%.2f", ingreso.getMonto()));
            System.out.println("  Categoría: " + categoria.getNombre());
            System.out.println("  Nuevo saldo: $" + String.format("%.2f", cuenta.obtenerBalance()));
        } catch (IllegalArgumentException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    /**
     * Ver reporte completo de ingresos
     */
    private void verReporteCompleto(Usuario usuarioActual) {
        if (usuarioActual.getCuentas().isEmpty()) {
            System.out.println("\n✗ No tienes cuentas registradas.");
            return;
        }

        Cuenta cuenta = seleccionarCuenta(usuarioActual);
        if (cuenta == null) return;

        ReporteIngresos reporte = new ReporteIngresos(cuenta, gestorIngresos);
        reporte.mostrarReporteCompleto();
    }

    /**
     * Ver resumen simple
     */
    private void verResumenIngresos(Usuario usuarioActual) {
        System.out.println("\n╔═════════════════════════════════════════╗");
        System.out.println("║        RESUMEN DE INGRESOS              ║");
        System.out.println("╚═════════════════════════════════════════╝");
        
        System.out.println("\nTotal de ingresos: $" + 
            String.format("%.2f", gestorIngresos.obtenerTotalIngresos()));
        System.out.println("Cantidad registrada: " + 
            gestorIngresos.obtenerTotalIngresoRegistrados());
        System.out.println("Promedio mensual: $" + 
            String.format("%.2f", gestorIngresos.obtenerPromedioMensual()));
        System.out.println("Tendencia: " + gestorIngresos.calcularTendencia());
    }

    /**
     * Ver ingresos por categoría
     */
    private void verIngresosPorCategoria(Usuario usuarioActual) {
        System.out.println("\n╔═════════════════════════════════════════╗");
        System.out.println("║    INGRESOS POR CATEGORÍA               ║");
        System.out.println("╚═════════════════════════════════════════╝");
        
        var ingresosPorCat = gestorIngresos.obtenerIngresosPorCategoria();
        
        if (ingresosPorCat.isEmpty()) {
            System.out.println("\n✗ Sin ingresos registrados.");
            return;
        }

        double total = ingresosPorCat.values().stream()
                .mapToDouble(Double::doubleValue)
                .sum();

        System.out.println();
        ingresosPorCat.entrySet().stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .forEach(entry -> {
                    double porcentaje = (entry.getValue() / total) * 100;
                    System.out.println(String.format("%-20s: $%10.2f (%5.1f%%)",
                            entry.getKey(),
                            entry.getValue(),
                            porcentaje));
                });

        System.out.println("─".repeat(41));
        System.out.println(String.format("%-20s: $%10.2f", "TOTAL", total));
    }

    /**
     * Ver proyección de ingresos
     */
    private void verProyeccion(Usuario usuarioActual) {
        System.out.println("\n╔═════════════════════════════════════════╗");
        System.out.println("║    PROYECCIÓN DE INGRESOS               ║");
        System.out.println("╚═════════════════════════════════════════╝");
        
        System.out.print("\n¿Cuántos meses deseas proyectar? (1-24): ");
        int meses = obtenerOpcion();

        if (meses < 1 || meses > 24) {
            System.out.println("✗ Rango inválido. Usa entre 1 y 24.");
            return;
        }

        if (usuarioActual.getCuentas().isEmpty()) {
            System.out.println("✗ No tienes cuentas.");
            return;
        }

        Cuenta cuenta = usuarioActual.getCuentas().get(0);
        ReporteIngresos reporte = new ReporteIngresos(cuenta, gestorIngresos);
        reporte.mostrarProyeccion(meses);
    }

    /**
     * Selecciona una cuenta del usuario
     */
    private Cuenta seleccionarCuenta(Usuario usuarioActual) {
        var cuentas = usuarioActual.getCuentas();
        
        if (cuentas.isEmpty()) {
            System.out.println("\n✗ Sin cuentas disponibles.");
            return null;
        }

        System.out.println("\nSelecciona una cuenta:");
        int i = 1;
        for (Cuenta cuenta : cuentas) {
            System.out.println(i + ". " + cuenta.getNumero() + 
                " (" + cuenta.getTipo() + ") - Saldo: $" + 
                String.format("%.2f", cuenta.getSaldo()));
            i++;
        }

        System.out.print("Opción: ");
        int opcion = obtenerOpcion() - 1;

        if (opcion >= 0 && opcion < cuentas.size()) {
            return cuentas.get(opcion);
        }

        System.out.println("✗ Opción inválida.");
        return null;
    }

    /**
     * Obtiene el nombre de categoría según opción
     */
    private String obtenerNombreCategoria(int opcion) {
        switch (opcion) {
            case 1: return "Salario";
            case 2: return "Freelance";
            case 3: return "Inversiones";
            case 4: return "Bonificación";
            default: return "Otro";
        }
    }

    /**
     * Obtiene una opción numérica
     */
    private int obtenerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Obtiene un monto numérico
     */
    private double obtenerMoneda() {
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("✗ Monto inválido.");
            return obtenerMoneda();
        }
    }
}
