package Helper_Attributes;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ThreadPoolDemo {

    @Test(invocationCount = 5, threadPoolSize = 2)
    public void test() {

        Reporter.log(
                "Thread ID : "
                + Thread.currentThread().getId(),
                true);
    }
}