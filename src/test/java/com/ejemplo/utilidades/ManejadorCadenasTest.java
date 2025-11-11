package com.ejemplo.utilidades;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class ManejadorCadenasTest {

    private ManejadorCadenas manejador;

    @BeforeEach
    void setUp() {
        manejador = new ManejadorCadenas();
    }

    @Test
    @DisplayName("Invertir cadena simple")
    void testInvertir() {
        assertEquals("dcba", manejador.invertir("abcd"));
        assertEquals("aloh", manejador.invertir("hola"));
    }

    @Test
    @DisplayName("Invertir cadena nula lanza excepción")
    void testInvertirNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> manejador.invertir(null));
    }

    @ParameterizedTest
    @DisplayName("Verificar palíndromos válidos")
    @ValueSource(strings = {
            "anita lava la tina",
            "oso",
            "reconocer",
            "a man a plan a canal panama"
    })
    void testPalindromosValidos(String texto) {
        assertTrue(manejador.esPalindromo(texto));
    }

    @ParameterizedTest
    @DisplayName("Verificar no palíndromos")
    @ValueSource(strings = {"hola", "java", "testing"})
    void testNoPalindromos(String texto) {
        assertFalse(manejador.esPalindromo(texto));
    }

    @ParameterizedTest
    @DisplayName("Contar vocales correctamente")
    @CsvSource({
            "hola, 2",
            "programación, 5",
            "xyz, 0",
            "aeiou, 5",
            "AEIOU, 5"
    })
    void testContarVocales(String texto, int esperado) {
        assertEquals(esperado, manejador.contarVocales(texto));
    }

    @Test
    @DisplayName("Contar vocales en texto nulo retorna cero")
    void testContarVocalesNulo() {
        assertEquals(0, manejador.contarVocales(null));
    }

    @ParameterizedTest
    @DisplayName("Capitalizar texto correctamente")
    @CsvSource({
            "hola mundo, Hola Mundo",
            "JAVA TESTING, Java Testing",
            "mIxEd CaSe, Mixed Case"
    })
    void testCapitalizar(String entrada, String esperado) {
        assertEquals(esperado, manejador.capitalizar(entrada));
    }

    @Test
    @DisplayName("Capitalizar texto vacío")
    void testCapitalizarVacio() {
        assertEquals("", manejador.capitalizar(""));
    }

    @ParameterizedTest
    @DisplayName("Contar palabras correctamente")
    @CsvSource({
            "hola mundo, 2",
            "una sola palabra test, 4",
            "palabra, 1",
            "'  espacios   extras  ', 2"
    })
    void testContarPalabras(String texto, int esperado) {
        assertEquals(esperado, manejador.contarPalabras(texto));
    }

    @Test
    @DisplayName("Contar palabras en texto vacío")
    void testContarPalabrasVacio() {
        assertEquals(0, manejador.contarPalabras(""));
        assertEquals(0, manejador.contarPalabras("   "));
    }

    @Test
    @DisplayName("Eliminar espacios de texto")
    void testEliminarEspacios() {
        assertEquals("holamundo", manejador.eliminarEspacios("hola mundo"));
        assertEquals("sinEspacios", manejador.eliminarEspacios("sin Espacios"));
    }

    @Nested
    @DisplayName("Pruebas de integración de cadenas")
    class IntegracionCadenasTest {

        @Test
        @DisplayName("Procesar texto completo")
        void testProcesamientoCompleto() {
            String texto = "anita lava la tina";

            assertAll(
                    () -> assertTrue(manejador.esPalindromo(texto)),
                    () -> assertEquals(8, manejador.contarVocales(texto)),
                    () -> assertEquals(4, manejador.contarPalabras(texto)),
                    () -> assertEquals("Anita Lava La Tina", manejador.capitalizar(texto))
            );
        }
    }
}