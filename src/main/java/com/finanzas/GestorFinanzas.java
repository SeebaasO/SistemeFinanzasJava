package com.finanzas;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que gestiona todas las operaciones del sistema de finanzas
 */
public class GestorFinanzas {
    private List<Usuario> usuarios;
    private List<Categoria> categorias;
    private int contadorUsuarios;
    private int contadorCuentas;
    private int contadorTransacciones;

    /**
     * Constructor del gestor de finanzas
     */
    public GestorFinanzas() {
        this.usuarios = new ArrayList<>();
        this.categorias = new ArrayList<>();
        this.contadorUsuarios = 1;
        this.contadorCuentas = 1;
        this.contadorTransacciones = 1;
        inicializarCategorias();
    }

    /**
     * Inicializa las categorías por defecto
     */
    private void inicializarCategorias() {
        this.categorias.add(new Categoria(1, "Alimentación", "Gastos en comida y bebida"));
        this.categorias.add(new Categoria(2, "Transporte", "Gastos en transporte"));
        this.categorias.add(new Categoria(3, "Utilidades", "Servicios públicos"));
        this.categorias.add(new Categoria(4, "Entretenimiento", "Gastos de entretenimiento"));
        this.categorias.add(new Categoria(5, "Salario", "Ingresos por salario"));
    }

    /**
     * Crea un nuevo usuario
     */
    public Usuario crearUsuario(String nombre, String email, String contrasena) {
        Usuario usuario = new Usuario(contadorUsuarios++, nombre, email, contrasena);
        this.usuarios.add(usuario);
        return usuario;
    }

    /**
     * Obtiene un usuario por su email
     */
    public Usuario obtenerUsuario(String email) {
        return this.usuarios.stream()
                .filter(u -> u.getEmail().equals(email))
                .findFirst()
                .orElse(null);
    }

    /**
     * Añade una cuenta a un usuario
     */
    public Cuenta crearCuenta(Usuario usuario, String numero, String tipo, double saldoInicial) {
        Cuenta cuenta = new Cuenta(contadorCuentas++, numero, tipo, saldoInicial);
        usuario.agregarCuenta(cuenta);
        return cuenta;
    }

    /**
     * Registra una transacción en una cuenta
     */
    public Transaccion registrarTransaccion(Cuenta cuenta, String descripcion, double monto,
                                            Transaccion.TipoTransaccion tipo, Categoria categoria) {
        Transaccion transaccion = new Transaccion(contadorTransacciones++, descripcion, monto, tipo, categoria);
        cuenta.agregarTransaccion(transaccion);
        return transaccion;
    }

    /**
     * Obtiene todas las categorías
     */
    public List<Categoria> obtenerCategorias() {
        return new ArrayList<>(this.categorias);
    }

    /**
     * Obtiene una categoría por su nombre
     */
    public Categoria obtenerCategoria(String nombre) {
        return this.categorias.stream()
                .filter(c -> c.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElse(null);
    }

    /**
     * Obtiene el número total de usuarios
     */
    public int obtenerTotalUsuarios() {
        return this.usuarios.size();
    }

    // Getters
    public List<Usuario> getUsuarios() {
        return new ArrayList<>(this.usuarios);
    }

    public List<Categoria> getCategorias() {
        return new ArrayList<>(this.categorias);
    }
}
