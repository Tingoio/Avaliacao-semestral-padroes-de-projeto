package Questao1;

public class LogisticsSystem {

    private static ReportFactory factory;

    public static void main(String[] args) {
        System.out.println("--- Iniciando Sistema de Logística ---");

        factory = new DailyReportFactory();
        factory.processAndSendReport();

        factory = new WeeklyReportFactory();
        factory.processAndSendReport();
    }
}