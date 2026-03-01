package ex_02_Oops_Abstraction;

public class LoginService {
//Zero Abstraction
    public boolean login(String username, String password) {

        if (username == null || password == null) {
            throw new IllegalArgumentException("Username or Password cannot be null");
        }

        // Simulating login validation logic
        if(username.equals("admin") && password.equals("admin123")) {
            return true;
        } else {
            return false;
        }
    }
}