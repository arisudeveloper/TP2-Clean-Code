package org.example.tp2.ex07;

public class PdfFactory implements RelatorioFactory {

    @Override
    public void gerarCabecalho() {
        System.out.println("Cabeçalho PDF");
    }

    @Override
    public void gerarCorpo() {
        System.out.println("Corpo PDF");
    }

    @Override
    public void gerarRodape() {
        System.out.println("Rodapé PDF");
    }
}