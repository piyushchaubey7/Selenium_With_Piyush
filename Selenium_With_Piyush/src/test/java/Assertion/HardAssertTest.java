package Assertion;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class HardAssertTest {

    @Test
    public void verifyTitle() {

        String expected = "Home";
        String actual = "Home";

        Assert.assertEquals(actual, expected);

        Reporter.log("Title Verified Successfully", true);
    }
}