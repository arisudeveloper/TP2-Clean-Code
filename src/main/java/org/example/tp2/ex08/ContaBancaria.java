package org.example.tp2.ex08;

public class ContaBancaria {
    private double saldo;

    public ContaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public boolean podeComprar(double valor) {
        return saldo >= valor;
    }

    public void realizarCompra(double valor) {
        if (podeComprar(valor)) {
            saldo -= valor;
        }
    }
}