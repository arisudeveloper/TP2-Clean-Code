package org.example.tp2.ex07;

public class CsvFactory implements RelatorioFactory {
    @Override
    public void gerarCabecalho() {
        System.out.println("Cabeçalho CSV");
    }

    @Override
    public void gerarCorpo() {
        System.out.println("Corpo CSV");
    }

    @Override
    public void gerarRodape() {
        System.out.println("Rodapé CSV");
    }
}