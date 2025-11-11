package com.ejemplo.banco;

public class TransaccionException extends Exception {
    public TransaccionException(String mensaje) {
        super(mensaje);
    }
}