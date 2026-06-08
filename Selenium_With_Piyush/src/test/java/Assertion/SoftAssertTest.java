package Assertion;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertTest {

    @Test
    public void test() {

        SoftAssert sa = new SoftAssert();

        sa.assertEquals("Login", "Home");

        Reporter.log("This line will execute", true);

        sa.assertAll();
    }
}