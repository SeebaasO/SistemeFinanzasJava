package com.finanzas;

import java.util.List;

/**
 * Ejemplo simple de uso del sistema de pasivos (deudas)
 */
public class EjemploPasivos {
    public static void main(String[] args) {
        System.out.println("========== DEMO: SISTEMA DE PASIVOS ==========\n");

        // Crear gestor de pasivos
        GestorPasivos gestor = new GestorPasivos();

        // Registrar algunas deudas
        System.out.println("1. Registrando deudas...\n");
        Pasivo deuda1 = gestor.registrarPasivo("Préstamo Personal", 5000, "Banco ABC");
        System.out.println("✓ " + deuda1.getDescripcion() + " - $" + deuda1.getMonto());

        Pasivo deuda2 = gestor.registrarPasivo("Tarjeta de Crédito", 2500, "Visa");
        System.out.println("✓ " + deuda2.getDescripcion() + " - $" + deuda2.getMonto());

        Pasivo deuda3 = gestor.registrarPasivo("Hipoteca", 150000, "Banco Hipotecario");
        System.out.println("✓ " + deuda3.getDescripcion() + " - $" + deuda3.getMonto());

        // Mostrar total de deudas
        System.out.println("\n2. Total de deudas pendientes:");
        System.out.println("   Cantidad: " + gestor.obtenerCantidadPasivos());
        System.out.println("   Monto: $" + String.format("%.2f", gestor.obtenerTotalPasivos()));

        // Mostrar deudas pendientes
        System.out.println("\n3. Deudas pendientes:");
        List<Pasivo> deudas = gestor.obtenerPasivosPendientes();
        for (Pasivo deuda : deudas) {
            System.out.println("   - " + deuda.getDescripcion() + " ($" + 
                             String.format("%.2f", deuda.getMonto()) + ") - Acreedor: " + 
                             deuda.getAcreedor());
        }

        // Pagar una deuda
        System.out.println("\n4. Pagando deuda ID 1...");
        gestor.pagarPasivo(1);
        System.out.println("✓ Deuda pagada exitosamente");

        // Mostrar lista actualizada
        System.out.println("\n5. Deudas pendientes actualizado:");
        System.out.println("   Cantidad: " + gestor.obtenerCantidadPasivos());
        System.out.println("   Monto: $" + String.format("%.2f", gestor.obtenerTotalPasivos()));

        System.out.println("\n========== FIN DE DEMO ==========");
    }
}
