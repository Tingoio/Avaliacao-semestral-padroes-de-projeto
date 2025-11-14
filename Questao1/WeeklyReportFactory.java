package Questao1;

public class WeeklyReportFactory extends ReportFactory {

    @Override
    public Report createReport() {
        return new WeeklyReport();
    }
}