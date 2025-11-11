package com.ejemplo.calculadora;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    private Calculadora calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new Calculadora();
    }

    @Test
    @DisplayName("Sumar dos números positivos")
    void testSumarPositivos() {
        int resultado = calculadora.sumar(5, 3);
        assertEquals(8, resultado, "5 + 3 debe ser 8");
    }

    @Test
    @DisplayName("Sumar números negativos")
    void testSumarNegativos() {
        assertEquals(-8, calculadora.sumar(-5, -3));
    }

    @ParameterizedTest
    @DisplayName("Pruebas parametrizadas de suma")
    @CsvSource({
            "1, 1, 2",
            "5, 3, 8",
            "-2, 2, 0",
            "100, 200, 300",
            "0, 0, 0"
    })
    void testSumarParametrizado(int a, int b, int esperado) {
        assertEquals(esperado, calculadora.sumar(a, b));
    }

    @Test
    @DisplayName("Restar dos números")
    void testRestar() {
        assertEquals(2, calculadora.restar(5, 3));
        assertEquals(-2, calculadora.restar(3, 5));
    }

    @Test
    @DisplayName("Multiplicar dos números")
    void testMultiplicar() {
        assertEquals(15, calculadora.multiplicar(5, 3));
        assertEquals(0, calculadora.multiplicar(5, 0));
        assertEquals(-15, calculadora.multiplicar(-5, 3));
    }

    @Test
    @DisplayName("Dividir dos números")
    void testDividir() {
        assertEquals(2.0, calculadora.dividir(6, 3), 0.001);
        assertEquals(2.5, calculadora.dividir(5, 2), 0.001);
    }

    @Test
    @DisplayName("División por cero lanza excepción")
    void testDivisionPorCero() {
        ArithmeticException exception = assertThrows(
                ArithmeticException.class,
                () -> calculadora.dividir(10, 0)
        );
        assertEquals("No se puede dividir por cero", exception.getMessage());
    }

    @Test
    @DisplayName("Calcular potencia")
    void testPotencia() {
        assertEquals(8.0, calculadora.potencia(2, 3));
        assertEquals(1.0, calculadora.potencia(5, 0));
        assertEquals(0.25, calculadora.potencia(2, -2), 0.001);
    }

    @Test
    @DisplayName("Calcular raíz cuadrada")
    void testRaizCuadrada() {
        assertEquals(5.0, calculadora.raizCuadrada(25), 0.001);
        assertEquals(3.0, calculadora.raizCuadrada(9), 0.001);
        assertEquals(0.0, calculadora.raizCuadrada(0), 0.001);
    }

    @Test
    @DisplayName("Raíz cuadrada de número negativo lanza excepción")
    void testRaizCuadradaNegativa() {
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.raizCuadrada(-4));
    }

    @Test
    @DisplayName("Calcular módulo")
    void testModulo() {
        assertEquals(1, calculadora.modulo(10, 3));
        assertEquals(0, calculadora.modulo(10, 5));
        assertEquals(2, calculadora.modulo(17, 5));
    }

    @Test
    @DisplayName("Módulo con divisor cero lanza excepción")
    void testModuloPorCero() {
        assertThrows(ArithmeticException.class,
                () -> calculadora.modulo(10, 0));
    }

    @Test
    @DisplayName("Verificar si un número es par")
    void testEsPar() {
        assertTrue(calculadora.esPar(4));
        assertTrue(calculadora.esPar(0));
        assertFalse(calculadora.esPar(3));
        assertFalse(calculadora.esPar(-5));
    }

    @Test
    @DisplayName("Calcular factorial")
    void testFactorial() {
        assertEquals(1, calculadora.factorial(0));
        assertEquals(1, calculadora.factorial(1));
        assertEquals(2, calculadora.factorial(2));
        assertEquals(6, calculadora.factorial(3));
        assertEquals(24, calculadora.factorial(4));
        assertEquals(120, calculadora.factorial(5));
    }

    @Test
    @DisplayName("Factorial de número negativo lanza excepción")
    void testFactorialNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.factorial(-1));
    }

    @Nested
    @DisplayName("Pruebas de operaciones combinadas")
    class OperacionesCombinadasTest {

        @Test
        @DisplayName("Operaciones múltiples en secuencia")
        void testOperacionesMultiples() {
            int resultado = calculadora.sumar(10, 5);      // 15
            resultado = calculadora.multiplicar(resultado, 2); // 30
            resultado = calculadora.restar(resultado, 10);     // 20

            assertEquals(20, resultado);
        }

        @Test
        @DisplayName("Calcular promedio usando operaciones")
        void testCalcularPromedio() {
            int suma = calculadora.sumar(10, 20);
            suma = calculadora.sumar(suma, 30);
            double promedio = calculadora.dividir(suma, 3);

            assertEquals(20.0, promedio, 0.001);
        }
    }

    @AfterEach
    void tearDown() {
        calculadora = null;
    }
}