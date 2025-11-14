package Questao2;

public class ModerateModelStrategy implements RiskCalculationStrategy {

    @Override
    public void calculateRiskProfile() {
        System.out.println("Calculando Risco (Modelo Moderado):");
        System.out.println("- Balanceando peso entre ações e fundos multimercado.");
        System.out.println("- Incluindo proteção com renda fixa.");
        System.out.println("Resultado: Perfil Moderado (Score: 50)");
    }
}