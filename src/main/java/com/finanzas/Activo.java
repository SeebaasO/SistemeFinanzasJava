package com.finanzas;

import java.time.LocalDateTime;

/**
 * Modelo simple para un activo (bien que tiene valor)
 */
public class Activo {
    private int id;
    private String nombre;
    private double valor;
    private LocalDateTime fechaRegistro;
    private boolean vendido;

    public Activo(int id, String nombre, double valor) {
        this.id = id;
        this.nombre = nombre;
        this.valor = valor;
        this.fechaRegistro = LocalDateTime.now();
        this.vendido = false;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getValor() { return valor; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public boolean isVendido() { return vendido; }

    public void setVendido(boolean vendido) { this.vendido = vendido; }

    @Override
    public String toString() {
        String estado = vendido ? "VENDIDO" : "ACTIVO";
        return "Activo{" + "id=" + id + ", nombre='" + nombre + '\'' + ", valor=$" + String.format("%.2f", valor) + ", estado=" + estado + '}';
    }
}
