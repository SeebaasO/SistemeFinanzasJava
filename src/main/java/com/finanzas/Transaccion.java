package com.finanzas;

import java.time.LocalDateTime;

/**
 * Clase que representa una transacción financiera
 */
public class Transaccion {
    private int id;
    private String descripcion;
    private double monto;
    private TipoTransaccion tipo; // INGRESO o EGRESO
    private Categoria categoria;
    private LocalDateTime fecha;

    /**
     * Constructor para crear una transacción
     */
    public Transaccion(int id, String descripcion, double monto, TipoTransaccion tipo, 
                      Categoria categoria) {
        this.id = id;
        this.descripcion = descripcion;
        this.monto = monto;
        this.tipo = tipo;
        this.categoria = categoria;
        this.fecha = LocalDateTime.now();
    }

    /**
     * Enum para tipos de transacción
     */
    public enum TipoTransaccion {
        INGRESO,
        EGRESO
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public TipoTransaccion getTipo() {
        return tipo;
    }

    public void setTipo(TipoTransaccion tipo) {
        this.tipo = tipo;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Transaccion{" +
                "id=" + id +
                ", descripcion='" + descripcion + '\'' +
                ", monto=" + monto +
                ", tipo=" + tipo +
                ", categoria=" + categoria.getNombre() +
                ", fecha=" + fecha +
                '}';
    }
}
