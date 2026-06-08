package Helper_Attributes;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class PriorityDemo {

    @Test(priority = 1)
    public void login() {
        Reporter.log("Login", true);
    }

    @Test(priority = 2)
    public void createContact() {
        Reporter.log("Create Contact", true);
    }

    @Test(priority = 3)
    public void logout() {
        Reporter.log("Logout", true);
    }
}