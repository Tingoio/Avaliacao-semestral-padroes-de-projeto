package Questao2;

public class ConservativeModelStrategy implements RiskCalculationStrategy {

    @Override
    public void calculateRiskProfile() {
        System.out.println("Calculando Risco (Modelo Conservador):");
        System.out.println("- Maximizando peso em renda fixa (Tesouro, CDBs).");
        System.out.println("- Minimizando exposição a ações.");
        System.out.println("Resultado: Perfil Conservador (Score: 20)");
    }
}