package org.example.tp2.ex07;

public class RelatorioService {

    public void gerarRelatorio(String tipo) {

        RelatorioFactory factory = switch (tipo.toUpperCase()) {
            case "PDF"  -> new PdfFactory();
            case "CSV"  -> new CsvFactory();
            case "JSON" -> new JsonFactory();
            default     -> null;
        };

        if (factory == null) {
            System.out.println("Tipo de relatório desconhecido!");
            return;
        }

        factory.gerarCabecalho();
        factory.gerarCorpo();
        factory.gerarRodape();
    }
}