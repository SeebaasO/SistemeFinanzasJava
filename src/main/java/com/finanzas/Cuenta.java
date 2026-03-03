package com.finanzas;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa una cuenta bancaria
 */
public class Cuenta {
    private int id;
    private String numero;
    private String tipo; // Ahorros, Corriente, etc.
    private double saldo;
    private List<Transaccion> transacciones;

    /**
     * Constructor para crear una cuenta
     */
    public Cuenta(int id, String numero, String tipo, double saldoInicial) {
        this.id = id;
        this.numero = numero;
        this.tipo = tipo;
        this.saldo = saldoInicial;
        this.transacciones = new ArrayList<>();
    }

    /**
     * Añade una transacción a la cuenta
     */
    public void agregarTransaccion(Transaccion transaccion) {
        if (transaccion.getTipo() == Transaccion.TipoTransaccion.INGRESO) {
            this.saldo += transaccion.getMonto();
        } else if (transaccion.getTipo() == Transaccion.TipoTransaccion.EGRESO) {
            if (this.saldo >= transaccion.getMonto()) {
                this.saldo -= transaccion.getMonto();
            } else {
                throw new IllegalArgumentException("Saldo insuficiente");
            }
        }
        this.transacciones.add(transaccion);
    }

    /**
     * Obtiene el balance actual de la cuenta
     */
    public double obtenerBalance() {
        return this.saldo;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public List<Transaccion> getTransacciones() {
        return transacciones;
    }

    public void setTransacciones(List<Transaccion> transacciones) {
        this.transacciones = transacciones;
    }

    @Override
    public String toString() {
        return "Cuenta{" +
                "id=" + id +
                ", numero='" + numero + '\'' +
                ", tipo='" + tipo + '\'' +
                ", saldo=" + saldo +
                ", transacciones=" + transacciones.size() +
                '}';
    }
}
