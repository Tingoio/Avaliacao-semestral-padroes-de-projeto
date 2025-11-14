package Questao2;

public class RiskAnalyzer {
    
    private RiskCalculationStrategy strategy;

    public void setCalculationStrategy(RiskCalculationStrategy strategy) {
        this.strategy = strategy;
    }

    public void analyzeClient() {
        if (strategy == null) {
            System.out.println("Erro: Nenhuma estratégia de cálculo definida.");
            return;
        }
        
        System.out.println("--- Iniciando Análise de Perfil ---");
        this.strategy.calculateRiskProfile();
        System.out.println("--- Análise Concluída ---\n");
    }
}