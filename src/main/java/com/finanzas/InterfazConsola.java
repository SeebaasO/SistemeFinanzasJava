package com.finanzas;

import java.util.Scanner;
import java.util.List;

/**
 * Clase que gestiona la interfaz de consola para el sistema de finanzas
 */
public class InterfazConsola {
    private GestorFinanzas gestor;
    private GestorIngresos gestorIngresos;
    private GestorPasivos gestorPasivos;
    private GestorActivos gestorActivos;
    private Scanner scanner;
    private Usuario usuarioActual;

    /**
     * Constructor de la interfaz de consola
     */
    public InterfazConsola(GestorFinanzas gestor) {
        this.gestor = gestor;
        this.gestorIngresos = new GestorIngresos();
        this.gestorPasivos = new GestorPasivos();
        this.gestorActivos = new GestorActivos();
        this.scanner = new Scanner(System.in);
        this.usuarioActual = null;
    }

    /**
     * Inicia el programa principal
     */
    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            mostrarMenuPrincipal();
            int opcion = obtenerOpcion();
            
            switch (opcion) {
                case 1:
                    registrarUsuario();
                    break;
                case 2:
                    iniciarSesion();
                    break;
                case 3:
                    salir = true;
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
        }
    }

    /**
     * Muestra el menú principal
     */
    private void mostrarMenuPrincipal() {
        System.out.println("\n========== SISTEMA DE FINANZAS ==========");
        System.out.println("1. Registrar nuevo usuario");
        System.out.println("2. Iniciar sesión");
        System.out.println("3. Salir");
        System.out.print("Selecciona una opción: ");
    }

    /**
     * Registra un nuevo usuario
     */
    private void registrarUsuario() {
        System.out.println("\n========== REGISTRO DE USUARIO ==========");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Contraseña: ");
        String contrasena = scanner.nextLine();

        Usuario usuario = gestor.crearUsuario(nombre, email, contrasena);
        System.out.println("✓ Usuario registrado exitosamente: " + usuario.getNombre());
    }

    /**
     * Inicia sesión con un usuario existente
     */
    private void iniciarSesion() {
        System.out.println("\n========== INICIAR SESIÓN ==========");
        System.out.print("Email: ");
        String email = scanner.nextLine();

        Usuario usuario = gestor.obtenerUsuario(email);
        
        if (usuario == null) {
            System.out.println("✗ Usuario no encontrado.");
            return;
        }

        System.out.print("Contraseña: ");
        String contrasena = scanner.nextLine();

        if (usuario.getContrasena().equals(contrasena)) {
            this.usuarioActual = usuario;
            System.out.println("✓ Bienvenido, " + usuario.getNombre() + "!");
            menuUsuario();
        } else {
            System.out.println("✗ Contraseña incorrecta.");
        }
    }

    /**
     * Muestra el menú del usuario autenticado
     */
    private void menuUsuario() {
        boolean salir = false;
        while (!salir && this.usuarioActual != null) {
            mostrarMenuUsuario();
            int opcion = obtenerOpcion();

            switch (opcion) {
                case 1:
                    mostrarCuentas();
                    break;
                case 2:
                    crearCuenta();
                    break;
                case 3:
                    ingresarGasto();
                    break;
                case 4:
                    ingresarIngreso();
                    break;
                case 5:
                    verTransacciones();
                    break;
                case 6:
                    verReporte();
                    break;
                case 7:
                    gestionarIngresos();
                    break;
                case 8:
                    gestionarPasivos();
                    break;
                case 9:
                    gestionarActivos();
                    break;
                case 10:
                    this.usuarioActual = null;
                    salir = true;
                    System.out.println("Sesión cerrada.");
                    break;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
        }
    }

    /**
     * Muestra el menú del usuario
     */
    private void mostrarMenuUsuario() {
        System.out.println("\n========== MENÚ USUARIO ==========");
        System.out.println("1. Ver cuentas");
        System.out.println("2. Crear nueva cuenta");
        System.out.println("3. Ingresar gasto");
        System.out.println("4. Ingresar ingreso");
        System.out.println("5. Ver transacciones");
        System.out.println("6. Ver reporte de gastos");
        System.out.println("7. Gestionar ingresos (Advanced)");
        System.out.println("8. Gestionar pasivos (Deudas)");
        System.out.println("9. Gestionar activos (Bienes)");
        System.out.println("10. Cerrar sesión");
        System.out.print("Selecciona una opción: ");
    }

    /**
     * Muestra las cuentas del usuario actual
     */
    private void mostrarCuentas() {
        List<Cuenta> cuentas = this.usuarioActual.getCuentas();
        
        if (cuentas.isEmpty()) {
            System.out.println("\n✗ No tienes cuentas registradas.");
            return;
        }

        System.out.println("\n========== TUS CUENTAS ==========");
        int i = 1;
        for (Cuenta cuenta : cuentas) {
            System.out.println(i + ". " + cuenta.getNumero() + " (" + cuenta.getTipo() + ")");
            System.out.println("   Saldo: $" + String.format("%.2f", cuenta.getSaldo()));
            i++;
        }
        System.out.println("\nSaldo total: $" + String.format("%.2f", this.usuarioActual.obtenerSaldoTotal()));
    }

    /**
     * Crea una nueva cuenta para el usuario actual
     */
    private void crearCuenta() {
        System.out.println("\n========== CREAR NUEVA CUENTA ==========");
        System.out.print("Número de cuenta: ");
        String numero = scanner.nextLine();
        System.out.print("Tipo de cuenta (Ahorros/Corriente): ");
        String tipo = scanner.nextLine();
        System.out.print("Saldo inicial: $");
        double saldo = obtenerMoneda();

        Cuenta cuenta = gestor.crearCuenta(this.usuarioActual, numero, tipo, saldo);
        System.out.println("✓ Cuenta creada exitosamente: " + cuenta.getNumero());
    }

    /**
     * Ingresa un gasto (egreso) en una cuenta
     */
    private void ingresarGasto() {
        Cuenta cuenta = seleccionarCuenta();
        if (cuenta == null) return;

        System.out.println("\n========== INGRESAR GASTO ==========");
        System.out.print("Descripción del gasto: ");
        String descripcion = scanner.nextLine();

        System.out.print("Monto: $");
        double monto = obtenerMoneda();

        mostrarCategoriasDisponibles();
        Categoria categoria = seleccionarCategoria();
        if (categoria == null) return;

        try {
            Transaccion transaccion = gestor.registrarTransaccion(
                    cuenta,
                    descripcion,
                    monto,
                    Transaccion.TipoTransaccion.EGRESO,
                    categoria
            );
            System.out.println("\n✓ Gasto registrado exitosamente");
            System.out.println("Nuevo saldo: $" + String.format("%.2f", cuenta.obtenerBalance()));
        } catch (IllegalArgumentException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    /**
     * Ingresa un ingreso en una cuenta
     */
    private void ingresarIngreso() {
        Cuenta cuenta = seleccionarCuenta();
        if (cuenta == null) return;

        System.out.println("\n========== INGRESAR INGRESO ==========");
        System.out.print("Descripción del ingreso: ");
        String descripcion = scanner.nextLine();

        System.out.print("Monto: $");
        double monto = obtenerMoneda();

        mostrarCategoriasDisponibles();
        Categoria categoria = seleccionarCategoria();
        if (categoria == null) return;

        Transaccion transaccion = gestor.registrarTransaccion(
                cuenta,
                descripcion,
                monto,
                Transaccion.TipoTransaccion.INGRESO,
                categoria
        );
        System.out.println("\n✓ Ingreso registrado exitosamente");
        System.out.println("Nuevo saldo: $" + String.format("%.2f", cuenta.obtenerBalance()));
    }

    /**
     * Permite al usuario seleccionar una de sus cuentas
     */
    private Cuenta seleccionarCuenta() {
        List<Cuenta> cuentas = this.usuarioActual.getCuentas();
        
        if (cuentas.isEmpty()) {
            System.out.println("\n✗ No tienes cuentas registradas. Crea una primero.");
            return null;
        }

        System.out.println("\n========== SELECCIONA UNA CUENTA ==========");
        int i = 1;
        for (Cuenta cuenta : cuentas) {
            System.out.println(i + ". " + cuenta.getNumero() + " - Saldo: $" + 
                             String.format("%.2f", cuenta.getSaldo()));
            i++;
        }

        System.out.print("Opción (número): ");
        int opcion = obtenerOpcion() - 1;

        if (opcion >= 0 && opcion < cuentas.size()) {
            return cuentas.get(opcion);
        } else {
            System.out.println("✗ Opción no válida.");
            return null;
        }
    }

    /**
     * Muestra las categorías disponibles
     */
    private void mostrarCategoriasDisponibles() {
        System.out.println("\nCategorías disponibles:");
        List<Categoria> categorias = gestor.obtenerCategorias();
        int i = 1;
        for (Categoria cat : categorias) {
            System.out.println(i + ". " + cat.getNombre());
            i++;
        }
    }

    /**
     * Permite al usuario seleccionar una categoría
     */
    private Categoria seleccionarCategoria() {
        List<Categoria> categorias = gestor.obtenerCategorias();
        System.out.print("Selecciona una categoría (número): ");
        int opcion = obtenerOpcion() - 1;

        if (opcion >= 0 && opcion < categorias.size()) {
            return categorias.get(opcion);
        } else {
            System.out.println("✗ Opción no válida.");
            return null;
        }
    }

    /**
     * Muestra las transacciones de una cuenta
     */
    private void verTransacciones() {
        Cuenta cuenta = seleccionarCuenta();
        if (cuenta == null) return;

        List<Transaccion> transacciones = cuenta.getTransacciones();

        if (transacciones.isEmpty()) {
            System.out.println("\n✗ No hay transacciones en esta cuenta.");
            return;
        }

        System.out.println("\n========== HISTORIAL DE TRANSACCIONES ==========");
        System.out.println(String.format("%-30s %-10s %-15s %-20s", "Descripción", "Tipo", "Monto", "Categoría"));
        System.out.println("=".repeat(75));

        for (Transaccion t : transacciones) {
            String tipo = t.getTipo() == Transaccion.TipoTransaccion.INGRESO ? "INGRESO" : "EGRESO";
            String monto = String.format("%.2f", t.getMonto());
            System.out.println(String.format("%-30s %-10s $%-14s %-20s", 
                    t.getDescripcion(), tipo, monto, t.getCategoria().getNombre()));
        }

        System.out.println("=".repeat(75));
        System.out.println("Saldo actual: $" + String.format("%.2f", cuenta.obtenerBalance()));
    }

    /**
     * Muestra un reporte de gastos por categoría
     */
    private void verReporte() {
        Cuenta cuenta = seleccionarCuenta();
        if (cuenta == null) return;

        ReporteFinanzas reporte = new ReporteFinanzas(cuenta);
        reporte.mostrarReporte();
    }

    /**
     * Gestiona los pasivos (deudas) del usuario
     */
    private void gestionarPasivos() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n========== GESTIONAR PASIVOS ==========");
            System.out.println("1. Registrar nueva deuda");
            System.out.println("2. Ver deudas pendientes");
            System.out.println("3. Marcar deuda como pagada");
            System.out.println("4. Ver total de deudas");
            System.out.println("5. Volver al menú anterior");
            System.out.print("Selecciona una opción: ");

            int opcion = obtenerOpcion();

            switch (opcion) {
                case 1:
                    registrarPasivo();
                    break;
                case 2:
                    verPasivosPendientes();
                    break;
                case 3:
                    pagarPasivo();
                    break;
                case 4:
                    verTotalPasivos();
                    break;
                case 5:
                    salir = true;
                    System.out.println("Volviendo al menú anterior...");
                    break;
                default:
                    System.out.println("✗ Opción no válida.");
            }
        }
    }

    /**
     * Gestiona los activos (bienes) del usuario
     */
    private void gestionarActivos() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n========== GESTIONAR ACTIVOS ==========");
            System.out.println("1. Registrar nuevo activo");
            System.out.println("2. Ver activos disponibles");
            System.out.println("3. Vender activo (marcar como vendido)");
            System.out.println("4. Ver total valor de activos");
            System.out.println("5. Volver al menú anterior");
            System.out.print("Selecciona una opción: ");

            int opcion = obtenerOpcion();

            switch (opcion) {
                case 1:
                    registrarActivo();
                    break;
                case 2:
                    verActivosDisponibles();
                    break;
                case 3:
                    venderActivo();
                    break;
                case 4:
                    verTotalActivos();
                    break;
                case 5:
                    salir = true;
                    System.out.println("Volviendo al menú anterior...");
                    break;
                default:
                    System.out.println("✗ Opción no válida.");
            }
        }
    }

    private void registrarActivo() {
        System.out.println("\n========== REGISTRAR ACTIVO ==========");
        System.out.print("Nombre del activo (ej: Auto, Laptop): ");
        String nombre = scanner.nextLine();

        System.out.print("Valor del activo: $");
        double valor = obtenerMoneda();

        try {
            Activo a = this.gestorActivos.registrarActivo(nombre, valor);
            System.out.println("\n✓ Activo registrado: ID " + a.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    private void verActivosDisponibles() {
        List<Activo> activos = this.gestorActivos.obtenerActivosDisponibles();

        if (activos.isEmpty()) {
            System.out.println("\n✓ No hay activos registrados o todos están vendidos.");
            return;
        }

        System.out.println("\n========== ACTIVOS DISPONIBLES ==========");
        for (Activo a : activos) {
            System.out.println(a.toString());
        }
    }

    private void venderActivo() {
        List<Activo> activos = this.gestorActivos.obtenerActivosDisponibles();
        if (activos.isEmpty()) {
            System.out.println("\n✓ No hay activos para vender.");
            return;
        }

        System.out.print("Ingresa el ID del activo a vender: ");
        int id = obtenerOpcion();
        this.gestorActivos.venderActivo(id);
        System.out.println("✓ Activo marcado como vendido.");
    }

    private void verTotalActivos() {
        double total = this.gestorActivos.obtenerValorTotal();
        int cantidad = this.gestorActivos.cantidadActivos();

        System.out.println("\n========== RESUMEN ACTIVOS ==========");
        System.out.println("Activos disponibles: " + cantidad);
        System.out.println("Valor total: $" + String.format("%.2f", total));
    }

    /**
     * Registra un nuevo pasivo (deuda)
     */
    private void registrarPasivo() {
        System.out.println("\n========== REGISTRAR DEUDA ==========");
        System.out.print("Descripción (ej: Préstamo, Tarjeta de crédito): ");
        String descripcion = scanner.nextLine();

        System.out.print("Acreedor (ej: Banco XYZ): ");
        String acreedor = scanner.nextLine();

        System.out.print("Monto adeudado: $");
        double monto = obtenerMoneda();

        try {
            Pasivo pasivo = this.gestorPasivos.registrarPasivo(descripcion, monto, acreedor);
            System.out.println("\n✓ Deuda registrada exitosamente");
            System.out.println("ID: " + pasivo.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    /**
     * Muestra todos los pasivos pendientes
     */
    private void verPasivosPendientes() {
        List<Pasivo> pasivos = this.gestorPasivos.obtenerPasivosPendientes();

        if (pasivos.isEmpty()) {
            System.out.println("\n✓ ¡No tienes deudas pendientes!");
            return;
        }

        System.out.println("\n========== DEUDAS PENDIENTES ==========");
        int i = 1;
        for (Pasivo pasivo : pasivos) {
            System.out.println("\n" + i + ". " + pasivo.getDescripcion());
            System.out.println("   Acreedor: " + pasivo.getAcreedor());
            System.out.println("   Monto: $" + String.format("%.2f", pasivo.getMonto()));
            System.out.println("   ID: " + pasivo.getId());
            i++;
        }
    }

    /**
     * Marca un pasivo como pagado
     */
    private void pagarPasivo() {
        List<Pasivo> pasivos = this.gestorPasivos.obtenerPasivosPendientes();

        if (pasivos.isEmpty()) {
            System.out.println("\n✓ No hay deudas pendientes para pagar.");
            return;
        }

        System.out.println("\n========== PAGAR DEUDA ==========");
        System.out.print("Ingresa el ID de la deuda a marcar como pagada: ");
        int id = obtenerOpcion();

        this.gestorPasivos.pagarPasivo(id);
        System.out.println("✓ Deuda marcada como pagada.");
    }

    /**
     * Muestra el total de deudas pendientes
     */
    private void verTotalPasivos() {
        double total = this.gestorPasivos.obtenerTotalPasivos();
        int cantidad = this.gestorPasivos.obtenerCantidadPasivos();

        System.out.println("\n========== RESUMEN DE DEUDAS ==========");
        System.out.println("Deudas pendientes: " + cantidad);
        System.out.println("Total adeudado: $" + String.format("%.2f", total));
    }

    /**
     * Abre la interfaz avanzada de gestión de ingresos
     */
    private void gestionarIngresos() {
        InterfazIngresos interfazIngresos = new InterfazIngresos(this.gestorIngresos);
        interfazIngresos.mostrarMenuIngresos(this.usuarioActual);
    }

    /**
     * Obtiene una opción numérica del usuario
     */
    private int obtenerOpcion() {
        try {
            int opcion = Integer.parseInt(scanner.nextLine());
            return opcion;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Obtiene un monto de dinero del usuario
     */
    private double obtenerMoneda() {
        try {
            double monto = Double.parseDouble(scanner.nextLine());
            return monto;
        } catch (NumberFormatException e) {
            System.out.println("✗ Monto inválido. Intenta de nuevo.");
            return obtenerMoneda();
        }
    }
}
