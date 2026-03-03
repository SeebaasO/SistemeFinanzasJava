package com.finanzas;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Pruebas unitarias para el sistema de finanzas
 */
public class GestorFinanzasTest {
    
    private GestorFinanzas gestor;
    private Usuario usuario;
    private Cuenta cuenta;

    @Before
    public void setUp() {
        // Inicializar antes de cada prueba
        gestor = new GestorFinanzas();
        usuario = gestor.crearUsuario("Test User", "test@example.com", "pass123");
        cuenta = gestor.crearCuenta(usuario, "987654321", "Ahorros", 1000.0);
    }

    @Test
    public void testCrearUsuario() {
        assertNotNull(usuario);
        assertEquals("Test User", usuario.getNombre());
        assertEquals("test@example.com", usuario.getEmail());
    }

    @Test
    public void testCrearCuenta() {
        assertNotNull(cuenta);
        assertEquals("987654321", cuenta.getNumero());
        assertEquals(1000.0, cuenta.getSaldo(), 0.01);
    }

    @Test
    public void testRegistrarIngreso() {
        Transaccion ingreso = gestor.registrarTransaccion(
                cuenta,
                "Depósito",
                500.0,
                Transaccion.TipoTransaccion.INGRESO,
                gestor.obtenerCategoria("Salario")
        );
        
        assertNotNull(ingreso);
        assertEquals(1500.0, cuenta.getSaldo(), 0.01);
    }

    @Test
    public void testRegistrarEgreso() {
        Transaccion egreso = gestor.registrarTransaccion(
                cuenta,
                "Compra",
                200.0,
                Transaccion.TipoTransaccion.EGRESO,
                gestor.obtenerCategoria("Alimentación")
        );
        
        assertNotNull(egreso);
        assertEquals(800.0, cuenta.getSaldo(), 0.01);
    }

    @Test
    public void testEgresoSaldoInsuficiente() {
        assertThrows(IllegalArgumentException.class, () -> {
            gestor.registrarTransaccion(
                    cuenta,
                    "Compra grande",
                    2000.0,
                    Transaccion.TipoTransaccion.EGRESO,
                    gestor.obtenerCategoria("Alimentación")
            );
        });
    }

    @Test
    public void testObtenerSaldoTotal() {
        Cuenta cuenta2 = gestor.crearCuenta(usuario, "111111111", "Corriente", 500.0);
        
        double saldoTotal = usuario.obtenerSaldoTotal();
        assertEquals(1500.0, saldoTotal, 0.01);
    }

    @Test
    public void testObtenerCategoria() {
        Categoria categoria = gestor.obtenerCategoria("Alimentación");
        assertNotNull(categoria);
        assertEquals("Alimentación", categoria.getNombre());
    }

    @Test
    public void testObtenerTotalUsuarios() {
        assertEquals(1, gestor.obtenerTotalUsuarios());
        
        gestor.crearUsuario("Otro Usuario", "otro@example.com", "pass456");
        assertEquals(2, gestor.obtenerTotalUsuarios());
    }
}
