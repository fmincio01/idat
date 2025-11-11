package com.ejemplo.banco;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class CuentaBancariaTest {

    private CuentaBancaria cuenta;

    @BeforeEach
    void setUp() {
        cuenta = new CuentaBancaria("Juan Pérez", 1000.0);
    }

    @Test
    @DisplayName("Crear cuenta con datos válidos")
    void testCrearCuentaValida() {
        assertEquals("Juan Pérez", cuenta.getTitular());
        assertEquals(1000.0, cuenta.getSaldo());
    }

    @Test
    @DisplayName("No permitir titular vacío")
    void testTitularVacio() {
        assertThrows(IllegalArgumentException.class,
                () -> new CuentaBancaria("", 1000));
    }

    @Test
    @DisplayName("No permitir saldo inicial negativo")
    void testSaldoInicialNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> new CuentaBancaria("Ana", -100));
    }

    @Test
    @DisplayName("Depositar monto válido aumenta el saldo")
    void testDepositarMontoValido() throws TransaccionException {
        cuenta.depositar(500);
        assertEquals(1500.0, cuenta.getSaldo());
    }

    @Test
    @DisplayName("Depositar monto negativo lanza excepción")
    void testDepositarMontoNegativo() {
        assertThrows(TransaccionException.class,
                () -> cuenta.depositar(-100));
    }

    @Test
    @DisplayName("Retirar monto válido disminuye el saldo")
    void testRetirarMontoValido() throws TransaccionException {
        cuenta.retirar(300);
        assertEquals(700.0, cuenta.getSaldo());
    }

    @Test
    @DisplayName("No permitir retirar más del saldo disponible")
    void testRetirarMontoExcesivo() {
        TransaccionException exception = assertThrows(
                TransaccionException.class,
                () -> cuenta.retirar(1500)
        );
        assertEquals("Saldo insuficiente", exception.getMessage());
    }

    @Nested
    @DisplayName("Pruebas de múltiples transacciones")
    class MultipleTransaccionesTest {

        @Test
        @DisplayName("Varias operaciones en secuencia")
        void testVariasOperaciones() throws TransaccionException {
            cuenta.depositar(500);  // 1500
            cuenta.retirar(200);    // 1300
            cuenta.depositar(100);  // 1400
            cuenta.retirar(400);    // 1000

            assertEquals(1000.0, cuenta.getSaldo());
        }
    }
}