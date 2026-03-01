package ex_02_Oops_Abstraction;

public class FirefoxDriverManager implements WebDriverManager {
//Full Abstraction
    @Override
    public void startDriver() {
        System.out.println("Starting Firefox Driver...");
    }

    @Override
    public void stopDriver() {
        System.out.println("Stopping Firefox Driver...");
    }
}