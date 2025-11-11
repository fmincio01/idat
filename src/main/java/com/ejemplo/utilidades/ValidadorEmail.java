package com.ejemplo.utilidades;

import java.util.regex.Pattern;

public class ValidadorEmail {

    private static final String EMAIL_REGEX =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    public boolean esEmailValido(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return Pattern.matches(EMAIL_REGEX, email);
    }

    public String extraerDominio(String email) {
        if (!esEmailValido(email)) {
            throw new IllegalArgumentException("Email inválido");
        }
        return email.substring(email.indexOf('@') + 1);
    }

    public String extraerUsuario(String email) {
        if (!esEmailValido(email)) {
            throw new IllegalArgumentException("Email inválido");
        }
        return email.substring(0, email.indexOf('@'));
    }
}