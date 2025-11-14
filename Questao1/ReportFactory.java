package Questao1;

public abstract class ReportFactory {

    public abstract Report createReport();

    public void processAndSendReport() {
        Report report = createReport();
        report.generate();
        System.out.println("Relatório processado e enviado pelo sistema central.\n");
    }
}