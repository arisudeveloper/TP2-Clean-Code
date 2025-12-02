package org.example.tp2.ex04;

public class Ajuste {

    public Produto aplicarDesconto(Produto produto) {
        double novoPreco = calcularDesconto(produto.getPreco());
        return new Produto(produto.getNome(), novoPreco);
    }

    private double calcularDesconto(double preco) {
        return preco - 10;
    }
}