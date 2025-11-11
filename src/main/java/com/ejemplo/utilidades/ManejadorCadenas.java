package com.ejemplo.utilidades;
//DATA
public class ManejadorCadenas {

    public String invertir(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("El texto no puede ser nulo");
        }
        return new StringBuilder(texto).reverse().toString();
    }

    public boolean esPalindromo(String texto) {
        if (texto == null) {
            return false;
        }
        String limpio = texto.replaceAll("\\s+", "").toLowerCase();
        return limpio.equals(new StringBuilder(limpio).reverse().toString());
    }

    public int contarVocales(String texto) {
        if (texto == null) {
            return 0;
        }
        int contador = 0;
        String vocales = "aeiouAEIOUáéíóúÁÉÍÓÚ";
        for (char c : texto.toCharArray()) {
            if (vocales.indexOf(c) != -1) {
                contador++;
            }
        }
        return contador;
    }

    public String capitalizar(String texto) {
        if (texto == null || texto.isEmpty()) {
            return texto;
        }
        String[] palabras = texto.split("\\s+");
        StringBuilder resultado = new StringBuilder();
        for (String palabra : palabras) {
            if (!palabra.isEmpty()) {
                resultado.append(Character.toUpperCase(palabra.charAt(0)))
                        .append(palabra.substring(1).toLowerCase())
                        .append(" ");
            }
        }
        return resultado.toString().trim();
    }

    public int contarPalabras(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            return 0;
        }
        return texto.trim().split("\\s+").length;
    }

    public String eliminarEspacios(String texto) {
        if (texto == null) {
            return null;
        }
        return texto.replaceAll("\\s+", "");
    }
}
