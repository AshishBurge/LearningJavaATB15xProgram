package ex_02_Oops_Abstraction;

public class LoginServiceTest {
    //Zero Abstraction
    public static void main(String[] args) {

        LoginService loginService = new LoginService();  // Direct object

        boolean result = loginService.login("admin", "admin13");

        if (result) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Login Failed");
        }
    }
}