package Selenium_With_Piyush;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class ExplicitWaitExample {
    public static void main(String[] args) {

        // Launch browser
        WebDriver driver = new ChromeDriver();

        // Open website
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        driver.manage().window().maximize();

        // Create Explicit Wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait for username field and enter data
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("username"))
        );
        username.sendKeys("john");

        // Wait for password field
        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("password"))
        );
        password.sendKeys("demo");

        // Wait for login button and click
        WebElement loginBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Log In']"))
        );
        loginBtn.click();

        // Wait for next page (validate login)
        wait.until(ExpectedConditions.titleContains("ParaBank"));

        // Validation
        if(driver.getTitle().contains("ParaBank")) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Login Failed");
        }

        // Close browser
        driver.quit();
        
        /*
         * 
         * Why this is IMPORTANT 🔥
No Thread.sleep() ❌
Handles slow elements ✔
Used in real projects + interviews
         */
    }
}