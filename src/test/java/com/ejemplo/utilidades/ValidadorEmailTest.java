package com.ejemplo.utilidades;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class ValidadorEmailTest {

    private ValidadorEmail validador;

    @BeforeEach
    void setUp() {
        validador = new ValidadorEmail();
    }

    @ParameterizedTest
    @DisplayName("Validar emails correctos")
    @ValueSource(strings = {
            "usuario@example.com",
            "test.user@domain.co",
            "admin+filter@company.org",
            "info@sub.domain.com"
    })
    void testEmailsValidos(String email) {
        assertTrue(validador.esEmailValido(email));
    }

    @ParameterizedTest
    @DisplayName("Rechazar emails inválidos")
    @ValueSource(strings = {
            "sin-arroba.com",
            "@sin-usuario.com",
            "sin-dominio@",
            "sin@punto",
            "",
            "espacios en@medio.com"
    })
    void testEmailsInvalidos(String email) {
        assertFalse(validador.esEmailValido(email));
    }

    @Test
    @DisplayName("Extraer dominio correctamente")
    void testExtraerDominio() {
        String dominio = validador.extraerDominio("usuario@example.com");
        assertEquals("example.com", dominio);
    }

    @Test
    @DisplayName("Extraer usuario correctamente")
    void testExtraerUsuario() {
        String usuario = validador.extraerUsuario("juan.perez@company.org");
        assertEquals("juan.perez", usuario);
    }

    @Test
    @DisplayName("Lanzar excepción al extraer dominio de email inválido")
    void testExtraerDominioEmailInvalido() {
        assertThrows(IllegalArgumentException.class,
                () -> validador.extraerDominio("email-invalido"));
    }
}