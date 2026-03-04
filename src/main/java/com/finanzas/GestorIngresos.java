package com.finanzas;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Clase especializada para gestionar ingresos de forma detallada
 */
public class GestorIngresos {
    private List<Transaccion> ingresos;
    private Map<String, Double> ingresosPorCategoria;

    /**
     * Constructor del gestor de ingresos
     */
    public GestorIngresos() {
        this.ingresos = new ArrayList<>();
        this.ingresosPorCategoria = new HashMap<>();
    }

    /**
     * Registra un nuevo ingreso
     */
    public Transaccion registrarIngreso(Cuenta cuenta, String descripcion, double monto, 
                                       Categoria categoria) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser positivo");
        }

        Transaccion ingreso = new Transaccion(
                ingresos.size() + 1,
                descripcion,
                monto,
                Transaccion.TipoTransaccion.INGRESO,
                categoria
        );

        this.ingresos.add(ingreso);
        cuenta.agregarTransaccion(ingreso);
        
        // Actualizar estadísticas
        actualizarEstadisticas();
        
        return ingreso;
    }

    /**
     * Obtiene el total de ingresos
     */
    public double obtenerTotalIngresos() {
        return this.ingresos.stream()
                .mapToDouble(Transaccion::getMonto)
                .sum();
    }

    /**
     * Obtiene ingresos de un mes específico
     */
    public double obtenerIngresosDelMes(int mes, int año) {
        return this.ingresos.stream()
                .filter(t -> t.getFecha().getMonthValue() == mes && 
                           t.getFecha().getYear() == año)
                .mapToDouble(Transaccion::getMonto)
                .sum();
    }

    /**
     * Obtiene ingresos de los últimos 12 meses
     */
    public double obtenerIngresosPrimerasMeses(int meses) {
        LocalDateTime hace = LocalDateTime.now().minusMonths(meses);
        return this.ingresos.stream()
                .filter(t -> t.getFecha().isAfter(hace))
                .mapToDouble(Transaccion::getMonto)
                .sum();
    }

    /**
     * Obtiene el ingreso promedio mensual
     */
    public double obtenerPromedioMensual() {
        if (this.ingresos.isEmpty()) return 0;
        
        Map<YearMonth, Double> ingresosAgrupados = this.ingresos.stream()
                .collect(Collectors.groupingBy(
                        t -> YearMonth.from(t.getFecha()),
                        Collectors.summingDouble(Transaccion::getMonto)
                ));
        
        double total = ingresosAgrupados.values().stream()
                .mapToDouble(Double::doubleValue)
                .sum();
        
        return total / Math.max(ingresosAgrupados.size(), 1);
    }

    /**
     * Obtiene ingresos agrupados por categoría
     */
    public Map<String, Double> obtenerIngresosPorCategoria() {
        return this.ingresos.stream()
                .collect(Collectors.groupingBy(
                        t -> t.getCategoria().getNombre(),
                        Collectors.summingDouble(Transaccion::getMonto)
                ));
    }

    /**
     * Obtiene el ingreso más alto registrado
     */
    public Transaccion obtenerIngresoMayor() {
        return this.ingresos.stream()
                .max(Comparator.comparingDouble(Transaccion::getMonto))
                .orElse(null);
    }

    /**
     * Obtiene el ingreso más bajo registrado
     */
    public Transaccion obtenerIngresoMenor() {
        return this.ingresos.stream()
                .min(Comparator.comparingDouble(Transaccion::getMonto))
                .orElse(null);
    }

    /**
     * Obtiene la categoría con más ingresos
     */
    public String obtenerCategoriaMayorIngreso() {
        return this.ingresosPorCategoria.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Sin categoría");
    }

    /**
     * Obtiene el número total de ingresos registrados
     */
    public int obtenerTotalIngresoRegistrados() {
        return this.ingresos.size();
    }

    /**
     * Obtiene todos los ingresos
     */
    public List<Transaccion> obtenerTodosLosIngresos() {
        return new ArrayList<>(this.ingresos);
    }

    /**
     * Filtra ingresos por categoría
     */
    public List<Transaccion> obtenerIngresosPorCategoria(String nombreCategoria) {
        return this.ingresos.stream()
                .filter(t -> t.getCategoria().getNombre()
                           .equalsIgnoreCase(nombreCategoria))
                .collect(Collectors.toList());
    }

    /**
     * Obtiene ingresos dentro de un rango de fechas
     */
    public List<Transaccion> obtenerIngresosPorFecha(LocalDateTime inicio, LocalDateTime fin) {
        return this.ingresos.stream()
                .filter(t -> t.getFecha().isAfter(inicio) && 
                           t.getFecha().isBefore(fin))
                .collect(Collectors.toList());
    }

    /**
     * Calcula la tendencia de ingresos (ascendente, descendente, estable)
     */
    public String calcularTendencia() {
        if (this.ingresos.size() < 2) return "Sin datos suficientes";

        double ingresoActual = obtenerIngresosPrimerasMeses(1);
        double ingresoAnterior = obtenerIngresosPrimerasMeses(2) - ingresoActual;

        if (ingresoActual > ingresoAnterior) {
            return "Ascendente (↑)";
        } else if (ingresoActual < ingresoAnterior) {
            return "Descendente (↓)";
        } else {
            return "Estable (→)";
        }
    }

    /**
     * Actualiza las estadísticas de ingresos
     */
    private void actualizarEstadisticas() {
        this.ingresosPorCategoria.clear();
        this.ingresosPorCategoria.putAll(obtenerIngresosPorCategoria());
    }

    /**
     * Limpia todos los ingresos (para testing)
     */
    public void limpiarIngresos() {
        this.ingresos.clear();
        this.ingresosPorCategoria.clear();
    }
}
