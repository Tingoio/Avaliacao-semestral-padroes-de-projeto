package Questao1;

public class WeeklyReport implements Report {

    @Override
    public void generate() {
        System.out.println("Gerando Relatório Semanal Consolidado...");
        System.out.println("- Conectando ao Data Warehouse para dados históricos da semana.");
        System.out.println("- Priorizando métricas de performance e tendências.");
        System.out.println("- Formatando em CSV e enviando para BI.");
        System.out.println("Relatório Semanal gerado com sucesso.");
    }
}