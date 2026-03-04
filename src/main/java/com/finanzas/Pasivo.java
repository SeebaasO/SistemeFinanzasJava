package com.finanzas;

import java.time.LocalDateTime;

/**
 * Clase que representa un pasivo (deuda u obligación)
 */
public class Pasivo {
    private int id;
    private String descripcion;
    private double monto;
    private String acreedor;
    private LocalDateTime fechaCreacion;
    private boolean pagado;

    /**
     * Constructor para crear un pasivo
     */
    public Pasivo(int id, String descripcion, double monto, String acreedor) {
        this.id = id;
        this.descripcion = descripcion;
        this.monto = monto;
        this.acreedor = acreedor;
        this.fechaCreacion = LocalDateTime.now();
        this.pagado = false;
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getDescripcion() { return descripcion; }
    public double getMonto() { return monto; }
    public String getAcreedor() { return acreedor; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public boolean isPagado() { return pagado; }

    public void setPagado(boolean pagado) { this.pagado = pagado; }

    @Override
    public String toString() {
        String estado = pagado ? "PAGADO" : "PENDIENTE";
        return "Pasivo{" +
                "id=" + id +
                ", descripcion='" + descripcion + '\'' +
                ", monto=$" + String.format("%.2f", monto) +
                ", acreedor='" + acreedor + '\'' +
                ", estado=" + estado +
                ", fecha=" + fechaCreacion +
                '}';
    }
}
