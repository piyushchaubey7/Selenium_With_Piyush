package TestNG;


import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void login() {
        System.out.println("Login Successful");
    }

    @Test
    public void createContact() {
        System.out.println("Contact Created");
    }

    @Test
    public void logout() {
        System.out.println("Logout Successful");
    }
}