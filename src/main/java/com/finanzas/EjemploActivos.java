package com.finanzas;

import java.util.List;

public class EjemploActivos {
    public static void main(String[] args) {
        System.out.println("========== DEMO: ACTIVOS (Bienes) ==========\n");
        GestorActivos gestor = new GestorActivos();

        Activo a1 = gestor.registrarActivo("Auto", 12000);
        Activo a2 = gestor.registrarActivo("Laptop", 900);
        Activo a3 = gestor.registrarActivo("Colección arte", 3000);

        System.out.println("Activos registrados:");
        List<Activo> activos = gestor.obtenerActivosDisponibles();
        for (Activo a : activos) System.out.println(" - " + a.getNombre() + " ($" + String.format("%.2f", a.getValor()) + ")");

        System.out.println("\nTotal valor: $" + String.format("%.2f", gestor.obtenerValorTotal()));

        System.out.println("\nVendiendo activo ID 2...");
        gestor.venderActivo(2);

        System.out.println("\nActivos disponibles actualizados:");
        for (Activo a : gestor.obtenerActivosDisponibles()) System.out.println(" - " + a);

        System.out.println("\nValor total actualizado: $" + String.format("%.2f", gestor.obtenerValorTotal()));
        System.out.println("\n========== FIN DEMO ==========");
    }
}
