package Selenium_With_Piyush;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
    public static void main(String[] args) throws InterruptedException {

        // Launch browser
        WebDriver driver = new ChromeDriver();

        // Open website
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        // Maximize window
        driver.manage().window().maximize();

        // Enter Username
        WebElement username = driver.findElement(By.name("username"));
        username.sendKeys("john");

        // Enter Password
        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys("demo");

        // Click Login button
        WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Log In']"));
        loginBtn.click();

        // Wait to see result
        Thread.sleep(3000);

        // Validate login (simple check)
        String title = driver.getTitle();
        if(title.contains("ParaBank")) {
            System.out.println("Login Test Passed");
        } else {
            System.out.println("Login Test Failed");
        }

        // Close browser
        driver.quit();
        
        
        /*
         *  Important Concepts Used
By.name() → textbox
By.xpath() → button
sendKeys() → input
click() → action
getTitle() → validation

         */
    }
}