package Questao2;

public class InvestmentPlatform {

    public static void main(String[] args) {
        
        RiskAnalyzer analyzer = new RiskAnalyzer();

        analyzer.setCalculationStrategy(new ConservativeModelStrategy());
        analyzer.analyzeClient();

        analyzer.setCalculationStrategy(new ModerateModelStrategy());
        analyzer.analyzeClient();

        analyzer.setCalculationStrategy(new AggressiveModelStrategy());
        analyzer.analyzeClient();
    }
}