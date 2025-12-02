package org.example.tp2.ex07;

public class JsonFactory implements RelatorioFactory{
    @Override
    public void gerarCabecalho() {
        System.out.println("Cabeçalho JSON");
    }

    @Override
    public void gerarCorpo() {
        System.out.println("Corpo JSON");
    }

    @Override
    public void gerarRodape() {
        System.out.println("Rodapé JSON");
    }
}