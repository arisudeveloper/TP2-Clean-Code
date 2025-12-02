package org.example.tp2.ex10;

public class Monitoramento {
    private int contadorAcessos = 0;

    public int getContadorAcessos() {
        return contadorAcessos;
    }

    public void registrarAcesso() {
        contadorAcessos++;
    }
}