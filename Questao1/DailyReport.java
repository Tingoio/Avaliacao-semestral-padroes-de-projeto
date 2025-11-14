package Questao1;

public class DailyReport implements Report {

    @Override
    public void generate() {
        System.out.println("Gerando Relatório Diário...");
        System.out.println("- Buscando dados de operações das últimas 24h.");
        System.out.println("- Priorizando métricas de entrega imediata.");
        System.out.println("- Formatando em PDF.");
        System.out.println("Relatório Diário gerado com sucesso.");
    }
}