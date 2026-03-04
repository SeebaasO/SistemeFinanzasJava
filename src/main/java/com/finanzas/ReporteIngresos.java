package com.finanzas;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase que genera reportes especializados de ingresos
 */
public class ReporteIngresos {
    private Cuenta cuenta;
    private GestorIngresos gestorIngresos;

    /**
     * Constructor del reporte de ingresos
     */
    public ReporteIngresos(Cuenta cuenta, GestorIngresos gestorIngresos) {
        this.cuenta = cuenta;
        this.gestorIngresos = gestorIngresos;
    }

    /**
     * Muestra un reporte completo de ingresos
     */
    public void mostrarReporteCompleto() {
        System.out.println("\n╔═════════════════════════════════════════════════════════════╗");
        System.out.println("║         REPORTE DETALLADO DE INGRESOS DE CUENTA             ║");
        System.out.println("╚═════════════════════════════════════════════════════════════╝");
        
        System.out.println("\nCuenta: " + cuenta.getNumero());
        System.out.println("Tipo: " + cuenta.getTipo());
        System.out.println("Saldo actual: $" + String.format("%.2f", cuenta.getSaldo()));
        System.out.println("═".repeat(61));

        mostrarResumenGeneral();
        System.out.println("\n" + "═".repeat(61));
        mostrarIngresosPorCategoria();
        System.out.println("\n" + "═".repeat(61));
        mostrarEstadisticas();
        System.out.println("\n" + "═".repeat(61));
        mostrarHistoricoReciente();
        System.out.println("\n" + "═".repeat(61));
    }

    /**
     * Muestra el resumen general de ingresos
     */
    private void mostrarResumenGeneral() {
        System.out.println("\n--- RESUMEN GENERAL ---");
        
        double totalIngresos = gestorIngresos.obtenerTotalIngresos();
        int cantidadIngresos = gestorIngresos.obtenerTotalIngresoRegistrados();
        double promedioIngreso = cantidadIngresos > 0 ? totalIngresos / cantidadIngresos : 0;
        double promediomensual = gestorIngresos.obtenerPromedioMensual();

        System.out.println(String.format("Total de ingresos:      $%.2f", totalIngresos));
        System.out.println(String.format("Cantidad de ingresos:   %d", cantidadIngresos));
        System.out.println(String.format("Ingreso promedio:       $%.2f", promedioIngreso));
        System.out.println(String.format("Promedio mensual:       $%.2f", promediomensual));
        System.out.println(String.format("Tendencia:              %s", gestorIngresos.calcularTendencia()));
    }

    /**
     * Muestra ingresos por categoría
     */
    private void mostrarIngresosPorCategoria() {
        System.out.println("\n--- INGRESOS POR CATEGORÍA ---");
        
        Map<String, Double> ingresosPorCat = gestorIngresos.obtenerIngresosPorCategoria();
        
        if (ingresosPorCat.isEmpty()) {
            System.out.println("Sin ingresos registrados aún.");
            return;
        }

        // Calcular total para porcentajes
        double totalIngresos = ingresosPorCat.values().stream()
                .mapToDouble(Double::doubleValue)
                .sum();

        // Mostrar cada categoría con porcentaje
        ingresosPorCat.entrySet().stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .forEach(entry -> {
                    double porcentaje = (entry.getValue() / totalIngresos) * 100;
                    System.out.println(String.format("  %-20s: $%10.2f  (%5.1f%%)",
                            entry.getKey(),
                            entry.getValue(),
                            porcentaje));
                });

        System.out.println(String.format("  %-20s: $%10.2f", "TOTAL", totalIngresos));
    }

    /**
     * Muestra estadísticas detalladas
     */
    private void mostrarEstadisticas() {
        System.out.println("\n--- ESTADÍSTICAS DETALLADAS ---");
        
        Transaccion ingresoMayor = gestorIngresos.obtenerIngresoMayor();
        Transaccion ingresoMenor = gestorIngresos.obtenerIngresoMenor();
        String categoriaMayor = gestorIngresos.obtenerCategoriaMayorIngreso();

        if (ingresoMayor != null) {
            System.out.println(String.format("Ingreso mayor:          $%.2f", ingresoMayor.getMonto()));
            System.out.println(String.format("  Descripción:          %s", ingresoMayor.getDescripcion()));
        }

        if (ingresoMenor != null) {
            System.out.println(String.format("Ingreso menor:          $%.2f", ingresoMenor.getMonto()));
            System.out.println(String.format("  Descripción:          %s", ingresoMenor.getDescripcion()));
        }

        System.out.println(String.format("Categoría principal:    %s", categoriaMayor));
        System.out.println(String.format("Últimos 3 meses:        $%.2f", gestorIngresos.obtenerIngresosPrimerasMeses(3)));
        System.out.println(String.format("Últimos 6 meses:        $%.2f", gestorIngresos.obtenerIngresosPrimerasMeses(6)));
    }

    /**
     * Muestra el historial reciente de ingresos
     */
    private void mostrarHistoricoReciente() {
        System.out.println("\n--- ÚLTIMOS 10 INGRESOS ---");
        
        List<Transaccion> ingresos = gestorIngresos.obtenerTodosLosIngresos();
        
        if (ingresos.isEmpty()) {
            System.out.println("Sin ingresos registrados.");
            return;
        }

        System.out.println(String.format("%-40s | %-15s | %10s", "Descripción", "Categoría", "Monto"));
        System.out.println("─".repeat(70));

        ingresos.stream()
                .skip(Math.max(0, ingresos.size() - 10))
                .sorted((a, b) -> b.getFecha().compareTo(a.getFecha()))
                .forEach(t -> {
                    System.out.println(String.format("%-40s | %-15s | $%9.2f",
                            t.getDescripcion().length() > 40 ? 
                                t.getDescripcion().substring(0, 37) + "..." : 
                                t.getDescripcion(),
                            t.getCategoria().getNombre(),
                            t.getMonto()));
                });
    }

    /**
     * Muestra un resumen simple de ingresos
     */
    public void mostrarResumenSimple() {
        System.out.println("\n--- RESUMEN DE INGRESOS ---");
        System.out.println("Total de ingresos: $" + String.format("%.2f", gestorIngresos.obtenerTotalIngresos()));
        System.out.println("Cantidad: " + gestorIngresos.obtenerTotalIngresoRegistrados());
        System.out.println("Promedio: $" + String.format("%.2f", gestorIngresos.obtenerPromedioMensual()));
        System.out.println("Tendencia: " + gestorIngresos.calcularTendencia());
    }

    /**
     * Compara ingresos de dos períodos
     */
    public void compararPeriodos(int mes1, int mes2, int año) {
        System.out.println("\n--- COMPARACIÓN DE PERÍODOS ---");
        
        double ingreso1 = gestorIngresos.obtenerIngresosDelMes(mes1, año);
        double ingreso2 = gestorIngresos.obtenerIngresosDelMes(mes2, año);
        double diferencia = ingreso2 - ingreso1;
        double porcentaje = ingreso1 > 0 ? (diferencia / ingreso1) * 100 : 0;

        System.out.println(String.format("Mes %d: $%.2f", mes1, ingreso1));
        System.out.println(String.format("Mes %d: $%.2f", mes2, ingreso2));
        System.out.println(String.format("Diferencia: $%.2f (%+.1f%%)", diferencia, porcentaje));
    }

    /**
     * Proyecta ingresos futuros basado en el promedio
     */
    public void mostrarProyeccion(int mesesFuturos) {
        System.out.println("\n--- PROYECCIÓN DE INGRESOS (Próximos " + mesesFuturos + " meses) ---");
        
        double promedioMensual = gestorIngresos.obtenerPromedioMensual();
        double proyeccion = promedioMensual * mesesFuturos;

        System.out.println(String.format("Promedio mensual: $%.2f", promedioMensual));
        System.out.println(String.format("Proyección: $%.2f", proyeccion));
        System.out.println("Nota: Basado en el promedio actual");
    }
}
