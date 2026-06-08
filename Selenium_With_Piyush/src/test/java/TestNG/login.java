package TestNG;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class login {

    @Test
    public void login() {

        WebDriver driver = new ChromeDriver();

        Reporter.log("Browser Opened", true);

        driver.get("http://localhost:8888/");

        Reporter.log("Application Opened", true);

        driver.findElement(By.name("user_name"))
              .sendKeys("admin");

        driver.findElement(By.name("user_password"))
              .sendKeys("Tiger");

        Reporter.log("Credentials Entered", true);

        driver.findElement(By.id("submitButton"))
              .click();

        Reporter.log("Login Successful", true);

        driver.quit();

        Reporter.log("Browser Closed", true);
    }
}