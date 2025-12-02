package org.example.tp2.ex03;
// EXERCICIO 3

public class Pedido {
    private Cliente cliente;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
    }
    public String getNomeCliente() {
        return cliente.getNome();
    }
}