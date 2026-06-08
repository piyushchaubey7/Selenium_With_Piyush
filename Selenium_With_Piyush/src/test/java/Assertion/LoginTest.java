package Assertion;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void verifyLoginPage() {

        WebDriver driver = new ChromeDriver();

        driver.get("http://localhost:8888/");

        String actualTitle = driver.getTitle();
        String expectedTitle = "vtiger CRM 5";

        Assert.assertEquals(actualTitle, expectedTitle);

        driver.quit();
    }
}