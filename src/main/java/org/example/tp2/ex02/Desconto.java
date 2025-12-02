package org.example.tp2.ex02;
// EXERCICIO 02

public class Desconto {
    private static final double valorMinimo = 1000;

    public double calcularDesconto(double valorTotalCompra) {
        return valorTotalCompra >= valorMinimo ? valorTotalCompra * 0.9 : valorTotalCompra;
    }
}