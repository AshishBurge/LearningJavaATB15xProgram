package ex_02_Oops_Abstraction;

public class DriverTest {
//Full Abstraction
    public static void main(String[] args) {

        WebDriverManager driver;

        driver = new ChromeDriverManager();
        driver.startDriver();
        driver.stopDriver();

        System.out.println("-------------");

        driver = new FirefoxDriverManager();
        driver.startDriver();
        driver.stopDriver();
    }
}