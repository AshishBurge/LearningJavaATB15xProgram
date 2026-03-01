package ex_02_Oops_Abstraction;

public class PDFReport extends ReportGenerator {
//Partial Abstraction
    @Override
    public void formatReport() {
        System.out.println("Formatting report as PDF...");
    }
}