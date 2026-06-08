package Helper_Attributes;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsDemo {

    @Test
    public void login() {
        Reporter.log("Login Successful", true);
    }

    @Test(dependsOnMethods = "login")
    public void createContact() {
        Reporter.log("Contact Created", true);
    }
}