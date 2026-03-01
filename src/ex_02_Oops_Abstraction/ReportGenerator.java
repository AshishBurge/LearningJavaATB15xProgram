package ex_02_Oops_Abstraction;

public abstract class ReportGenerator {
//Partial Abstraction

    // Concrete method (common logic)
    public void generateReport() {
        fetchData();
        formatReport();
        saveReport();
    }

    private void fetchData() {
        System.out.println("Fetching data from database...");
    }

    private void saveReport() {
        System.out.println("Saving report to system...");
    }

    // Abstract method (child must implement)
    public abstract void formatReport();
}