package com.ejemplo.banco;

public class CuentaBancaria {
    private String titular;
    private double saldo;
    private static final double SALDO_MINIMO = 0;

    public CuentaBancaria(String titular, double saldoInicial) {
        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("El titular no puede estar vacío");
        }
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
        }
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double monto) throws TransaccionException {
        if (monto <= 0) {
            throw new TransaccionException("El monto debe ser positivo");
        }
        saldo += monto;
    }

    public void retirar(double monto) throws TransaccionException {
        if (monto <= 0) {
            throw new TransaccionException("El monto debe ser positivo");
        }
        if (saldo - monto < SALDO_MINIMO) {
            throw new TransaccionException("Saldo insuficiente");
        }
        saldo -= monto;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }
}