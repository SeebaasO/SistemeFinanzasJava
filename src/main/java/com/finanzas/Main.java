package com.finanzas;

/**
 * Clase principal para demostrar el funcionamiento del sistema
 */
public class Main {

    public static void main(String[] args) {
        // Crear el gestor de finanzas
        GestorFinanzas gestor = new GestorFinanzas();

        // Crear un usuario
        Usuario usuario = gestor.crearUsuario("Juan Pérez", "juan@example.com", "password123");
        System.out.println("Usuario creado: " + usuario);

        // Crear una cuenta para el usuario
        Cuenta cuenta = gestor.crearCuenta(usuario, "123456789", "Ahorros", 1000.0);
        System.out.println("Cuenta creada: " + cuenta);

        // Obtener categorías
        System.out.println("\nCategorías disponibles:");
        for (Categoria cat : gestor.obtenerCategorias()) {
            System.out.println(cat);
        }

        // Registrar algunas transacciones
        System.out.println("\n--- Registrando transacciones ---");
        
        // Ingreso de salario
        Transaccion ingreso = gestor.registrarTransaccion(
                cuenta,
                "Salario mensual",
                2500.0,
                Transaccion.TipoTransaccion.INGRESO,
                gestor.obtenerCategoria("Salario")
        );
        System.out.println("Transacción registrada: " + ingreso);
        System.out.println("Balance actual: $" + cuenta.obtenerBalance());

        // Egreso de alimentación
        Transaccion egreso1 = gestor.registrarTransaccion(
                cuenta,
                "Compra en supermercado",
                150.0,
                Transaccion.TipoTransaccion.EGRESO,
                gestor.obtenerCategoria("Alimentación")
        );
        System.out.println("Transacción registrada: " + egreso1);
        System.out.println("Balance actual: $" + cuenta.obtenerBalance());

        // Egreso de transporte
        Transaccion egreso2 = gestor.registrarTransaccion(
                cuenta,
                "Gasolina",
                100.0,
                Transaccion.TipoTransaccion.EGRESO,
                gestor.obtenerCategoria("Transporte")
        );
        System.out.println("Transacción registrada: " + egreso2);
        System.out.println("Balance actual: $" + cuenta.obtenerBalance());

        // Mostrar historial de transacciones
        System.out.println("\n--- Historial de transacciones ---");
        for (Transaccion t : cuenta.getTransacciones()) {
            System.out.println(t);
        }

        System.out.println("\nSaldo total del usuario: $" + usuario.obtenerSaldoTotal());
    }
}
