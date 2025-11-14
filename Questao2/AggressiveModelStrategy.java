package Questao2;

public class AggressiveModelStrategy implements RiskCalculationStrategy {

    @Override
    public void calculateRiskProfile() {
        System.out.println("Calculando Risco (Modelo Agressivo):");
        System.out.println("- Maximizando peso em ações de alta volatilidade.");
        System.out.println("- Minimizando peso em renda fixa.");
        System.out.println("Resultado: Perfil Agressivo (Score: 90)");
    }
}