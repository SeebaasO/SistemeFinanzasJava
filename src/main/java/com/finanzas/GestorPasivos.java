package com.finanzas;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase para gestionar pasivos (deudas)
 */
public class GestorPasivos {
    private List<Pasivo> pasivos;
    private int contador;

    /**
     * Constructor
     */
    public GestorPasivos() {
        this.pasivos = new ArrayList<>();
        this.contador = 1;
    }

    /**
     * Registra un nuevo pasivo
     */
    public Pasivo registrarPasivo(String descripcion, double monto, String acreedor) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser positivo");
        }
        Pasivo pasivo = new Pasivo(contador++, descripcion, monto, acreedor);
        this.pasivos.add(pasivo);
        return pasivo;
    }

    /**
     * Obtiene total de pasivos pendientes
     */
    public double obtenerTotalPasivos() {
        return this.pasivos.stream()
                .filter(p -> !p.isPagado())
                .mapToDouble(Pasivo::getMonto)
                .sum();
    }

    /**
     * Marca un pasivo como pagado
     */
    public void pagarPasivo(int id) {
        this.pasivos.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .ifPresent(p -> p.setPagado(true));
    }

    /**
     * Obtiene todos los pasivos pendientes
     */
    public List<Pasivo> obtenerPasivosPendientes() {
        return this.pasivos.stream()
                .filter(p -> !p.isPagado())
                .collect(Collectors.toList());
    }

    /**
     * Obtiene todos los pasivos
     */
    public List<Pasivo> obtenerTodosPasivos() {
        return new ArrayList<>(this.pasivos);
    }

    /**
     * Obtiene cantidad de pasivos pendientes
     */
    public int obtenerCantidadPasivos() {
        return (int) this.pasivos.stream()
                .filter(p -> !p.isPagado())
                .count();
    }
}
