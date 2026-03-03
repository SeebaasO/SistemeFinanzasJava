package com.finanzas;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa un usuario del sistema
 */
public class Usuario {
    private int id;
    private String nombre;
    private String email;
    private String contrasena;
    private List<Cuenta> cuentas;

    /**
     * Constructor para crear un usuario
     */
    public Usuario(int id, String nombre, String email, String contrasena) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.contrasena = contrasena;
        this.cuentas = new ArrayList<>();
    }

    /**
     * Añade una cuenta al usuario
     */
    public void agregarCuenta(Cuenta cuenta) {
        this.cuentas.add(cuenta);
    }

    /**
     * Obtiene una cuenta por su número
     */
    public Cuenta obtenerCuenta(String numero) {
        return this.cuentas.stream()
                .filter(c -> c.getNumero().equals(numero))
                .findFirst()
                .orElse(null);
    }

    /**
     * Obtiene el saldo total de todas las cuentas
     */
    public double obtenerSaldoTotal() {
        return this.cuentas.stream()
                .mapToDouble(Cuenta::getSaldo)
                .sum();
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public List<Cuenta> getCuentas() {
        return cuentas;
    }

    public void setCuentas(List<Cuenta> cuentas) {
        this.cuentas = cuentas;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", cuentas=" + cuentas.size() +
                '}';
    }
}
