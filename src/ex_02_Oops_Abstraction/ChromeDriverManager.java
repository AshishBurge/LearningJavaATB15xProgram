package ex_02_Oops_Abstraction;

public class ChromeDriverManager implements WebDriverManager {
//Full Abstraction
    @Override
    public void startDriver() {
        System.out.println("Starting Chrome Driver...");
    }

    @Override
    public void stopDriver() {
        System.out.println("Stopping Chrome Driver...");
    }
}