package com.finanzas;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Gestor simple para activos
 */
public class GestorActivos {
    private List<Activo> activos;
    private int contador;

    public GestorActivos() {
        this.activos = new ArrayList<>();
        this.contador = 1;
    }

    public Activo registrarActivo(String nombre, double valor) {
        if (valor <= 0) throw new IllegalArgumentException("El valor debe ser positivo");
        Activo a = new Activo(contador++, nombre, valor);
        activos.add(a);
        return a;
    }

    public List<Activo> obtenerActivosDisponibles() {
        return activos.stream().filter(a -> !a.isVendido()).collect(Collectors.toList());
    }

    public List<Activo> obtenerTodosActivos() {
        return new ArrayList<>(activos);
    }

    public void venderActivo(int id) {
        activos.stream().filter(a -> a.getId() == id).findFirst().ifPresent(a -> a.setVendido(true));
    }

    public double obtenerValorTotal() {
        return activos.stream().filter(a -> !a.isVendido()).mapToDouble(Activo::getValor).sum();
    }

    public int cantidadActivos() {
        return (int) activos.stream().filter(a -> !a.isVendido()).count();
    }
}
