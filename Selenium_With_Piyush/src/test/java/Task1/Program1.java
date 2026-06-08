package Task1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program1 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

     
        driver.get("https://automationwithpiyush.vercel.app/locators.html");
        driver.manage().window().maximize();

      
        WebElement username = driver.findElement(By.id("user_login_field"));
        username.sendKeys("Piyush");

        WebElement password = driver.findElement(By.name("security_passphrase"));
        password.sendKeys("123456");

 
        driver.findElement(By.className("submit_btn")).click();

        Thread.sleep(2000);

        driver.findElement(By.linkText("Reset Password")).click();

        Thread.sleep(2000);
       
        driver.findElement(By.partialLinkText("Logout User")).click();

        Thread.sleep(2000);
       
        driver.findElement(By.name("contact_email")).sendKeys("test@mail.com");

        Thread.sleep(2000);

      
        driver.quit();
    }
}