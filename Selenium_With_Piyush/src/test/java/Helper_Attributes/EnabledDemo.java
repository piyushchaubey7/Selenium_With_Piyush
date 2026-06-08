package Helper_Attributes;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class EnabledDemo {

    @Test
    public void login() {
        Reporter.log("Login", true);
    }

    @Test(enabled = false)
    public void deleteContact() {
        Reporter.log("Delete Contact", true);
    }
}