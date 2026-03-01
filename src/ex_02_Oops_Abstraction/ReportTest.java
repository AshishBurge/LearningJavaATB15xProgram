package ex_02_Oops_Abstraction;

public class ReportTest {
//Partial Abstraction
    public static void main(String[] args) {

        ReportGenerator report = new PDFReport();
        report.generateReport();

        System.out.println("---------------");

        report = new ExcelReport();
        report.generateReport();
    }
}