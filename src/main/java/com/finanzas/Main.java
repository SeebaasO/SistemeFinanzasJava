package com.finanzas;

/**
 * Clase principal del sistema de finanzas
 * Inicia la interfaz de consola interactiva
 */
public class Main {

    public static void main(String[] args) {
        // Crear el gestor de finanzas
        GestorFinanzas gestor = new GestorFinanzas();

        // Crear y mostrar la interfaz de consola
        InterfazConsola interfaz = new InterfazConsola(gestor);
        interfaz.iniciar();
    }
}
