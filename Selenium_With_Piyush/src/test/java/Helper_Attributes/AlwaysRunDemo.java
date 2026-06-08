package Helper_Attributes;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class AlwaysRunDemo {

    @Test
    public void login() {
        Reporter.log("Login Failed", true);
        int a = 10 / 0;
    }

    @Test(dependsOnMethods = "login", alwaysRun = true)
    public void logout() {
        Reporter.log("Logout Executed", true);
    }
}