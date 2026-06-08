package Helper_Attributes;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class InvocationDemo {

    @Test(invocationCount = 5)
    public void test() {
        Reporter.log("Test Executed", true);
    }
}