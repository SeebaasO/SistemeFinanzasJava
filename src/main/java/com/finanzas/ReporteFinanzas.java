package com.finanzas;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.time.LocalDateTime;

/**
 * Clase que genera reportes de finanzas
 */
public class ReporteFinanzas {
    private Cuenta cuenta;

    /**
     * Constructor del reporte de finanzas
     */
    public ReporteFinanzas(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    /**
     * Muestra el reporte completo
     */
    public void mostrarReporte() {
        System.out.println("\n========== REPORTE DE FINANZAS ==========");
        System.out.println("Cuenta: " + cuenta.getNumero());
        System.out.println("Tipo: " + cuenta.getTipo());
        System.out.println("Saldo actual: $" + String.format("%.2f", cuenta.getSaldo()));
        System.out.println();
        // Totales de la última semana (7 días)
        double ingresosSemana = obtenerTotalIngresosSemanal();
        double gastosSemana = obtenerTotalGastosSemanal();
        System.out.println("--- TOTAL SEMANAL (últimos 7 días) ---");
        System.out.println(String.format("Ingresos: $%.2f", ingresosSemana));
        System.out.println(String.format("Gastos:   $%.2f", gastosSemana));
        System.out.println(String.format("Diferencia: $%.2f", ingresosSemana - gastosSemana));
        System.out.println();

        // Totales del mes actual
        double ingresosMes = obtenerTotalIngresosMensual();
        double gastosMes = obtenerTotalGastosMensual();
        System.out.println("--- TOTAL MENSUAL (mes actual) ---");
        System.out.println(String.format("Ingresos: $%.2f", ingresosMes));
        System.out.println(String.format("Gastos:   $%.2f", gastosMes));
        System.out.println(String.format("Diferencia: $%.2f", ingresosMes - gastosMes));
        System.out.println();

        mostrarResumenPorCategoria();
        mostrarResumenPorTipo();
    }

    /**
     * Muestra un resumen de gastos/ingresos por categoría
     */
    private void mostrarResumenPorCategoria() {
        Map<String, Double> gastosPorCategoria = new HashMap<>();
        Map<String, Double> ingresosPorCategoria = new HashMap<>();

        for (Transaccion t : cuenta.getTransacciones()) {
            String categoriaNombre = t.getCategoria().getNombre();
            
            if (t.getTipo() == Transaccion.TipoTransaccion.EGRESO) {
                gastosPorCategoria.put(categoriaNombre, 
                    gastosPorCategoria.getOrDefault(categoriaNombre, 0.0) + t.getMonto());
            } else {
                ingresosPorCategoria.put(categoriaNombre, 
                    ingresosPorCategoria.getOrDefault(categoriaNombre, 0.0) + t.getMonto());
            }
        }

        if (!ingresosPorCategoria.isEmpty()) {
            System.out.println("--- INGRESOS POR CATEGORÍA ---");
            double totalIngresos = 0;
            for (Map.Entry<String, Double> entry : ingresosPorCategoria.entrySet()) {
                System.out.println(String.format("%-25s: $%.2f", entry.getKey(), entry.getValue()));
                totalIngresos += entry.getValue();
            }
            System.out.println(String.format("%-25s: $%.2f", "TOTAL INGRESOS", totalIngresos));
        }

        if (!gastosPorCategoria.isEmpty()) {
            System.out.println("\n--- GASTOS POR CATEGORÍA ---");
            double totalGastos = 0;
            for (Map.Entry<String, Double> entry : gastosPorCategoria.entrySet()) {
                System.out.println(String.format("%-25s: $%.2f", entry.getKey(), entry.getValue()));
                totalGastos += entry.getValue();
            }
            System.out.println(String.format("%-25s: $%.2f", "TOTAL GASTOS", totalGastos));
        }
    }

    /**
     * Muestra un resumen de ingresos vs gastos
     */
    private void mostrarResumenPorTipo() {
        double totalIngresos = 0;
        double totalGastos = 0;

        for (Transaccion t : cuenta.getTransacciones()) {
            if (t.getTipo() == Transaccion.TipoTransaccion.INGRESO) {
                totalIngresos += t.getMonto();
            } else {
                totalGastos += t.getMonto();
            }
        }

        System.out.println("\n--- RESUMEN GENERAL ---");
        System.out.println(String.format("Total de ingresos: $%.2f", totalIngresos));
        System.out.println(String.format("Total de gastos:   $%.2f", totalGastos));
        System.out.println(String.format("Diferencia:        $%.2f", totalIngresos - totalGastos));
    }

    /**
     * Obtiene el total de gastos en una categoría específica
     */
    public double obtenerGastosEnCategoria(String nombreCategoria) {
        return cuenta.getTransacciones().stream()
                .filter(t -> t.getTipo() == Transaccion.TipoTransaccion.EGRESO &&
                            t.getCategoria().getNombre().equalsIgnoreCase(nombreCategoria))
                .mapToDouble(Transaccion::getMonto)
                .sum();
    }

    /**
     * Obtiene el total de ingresos en una categoría específica
     */
    public double obtenerIngresosEnCategoria(String nombreCategoria) {
        return cuenta.getTransacciones().stream()
                .filter(t -> t.getTipo() == Transaccion.TipoTransaccion.INGRESO &&
                            t.getCategoria().getNombre().equalsIgnoreCase(nombreCategoria))
                .mapToDouble(Transaccion::getMonto)
                .sum();
    }

    /**
     * Obtiene el total de gastos
     */
    public double obtenerTotalGastos() {
        return cuenta.getTransacciones().stream()
                .filter(t -> t.getTipo() == Transaccion.TipoTransaccion.EGRESO)
                .mapToDouble(Transaccion::getMonto)
                .sum();
    }

        /**
         * Obtiene el total de gastos en los últimos 7 días
         */
        public double obtenerTotalGastosSemanal() {
        LocalDateTime desde = LocalDateTime.now().minusDays(7);
        return cuenta.getTransacciones().stream()
            .filter(t -> t.getFecha() != null && t.getFecha().isAfter(desde) &&
                t.getTipo() == Transaccion.TipoTransaccion.EGRESO)
            .mapToDouble(Transaccion::getMonto)
            .sum();
        }

    /**
     * Obtiene el total de ingresos
     */
    public double obtenerTotalIngresos() {
        return cuenta.getTransacciones().stream()
                .filter(t -> t.getTipo() == Transaccion.TipoTransaccion.INGRESO)
                .mapToDouble(Transaccion::getMonto)
                .sum();
    }

        /**
         * Obtiene el total de ingresos en los últimos 7 días
         */
        public double obtenerTotalIngresosSemanal() {
        LocalDateTime desde = LocalDateTime.now().minusDays(7);
        return cuenta.getTransacciones().stream()
            .filter(t -> t.getFecha() != null && t.getFecha().isAfter(desde) &&
                t.getTipo() == Transaccion.TipoTransaccion.INGRESO)
            .mapToDouble(Transaccion::getMonto)
            .sum();
        }

            /**
             * Obtiene el total de gastos del mes actual
             */
            public double obtenerTotalGastosMensual() {
            LocalDateTime ahora = LocalDateTime.now();
            int mes = ahora.getMonthValue();
            int anio = ahora.getYear();
            return cuenta.getTransacciones().stream()
                .filter(t -> t.getFecha() != null &&
                    t.getFecha().getMonthValue() == mes &&
                    t.getFecha().getYear() == anio &&
                    t.getTipo() == Transaccion.TipoTransaccion.EGRESO)
                .mapToDouble(Transaccion::getMonto)
                .sum();
            }

            /**
             * Obtiene el total de ingresos del mes actual
             */
            public double obtenerTotalIngresosMensual() {
            LocalDateTime ahora = LocalDateTime.now();
            int mes = ahora.getMonthValue();
            int anio = ahora.getYear();
            return cuenta.getTransacciones().stream()
                .filter(t -> t.getFecha() != null &&
                    t.getFecha().getMonthValue() == mes &&
                    t.getFecha().getYear() == anio &&
                    t.getTipo() == Transaccion.TipoTransaccion.INGRESO)
                .mapToDouble(Transaccion::getMonto)
                .sum();
            }
}
