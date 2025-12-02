package org.example.tp2.ex03;

public class ClienteFactory {

    public static Cliente criarCliente(String nome, String email) {
        if (nome == null || email == null) {
            return new ClienteNull();
        }
        return new Cliente(nome, email);
    }
}
