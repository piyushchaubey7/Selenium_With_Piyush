package Selenium_With_Piyush;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pmh {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://pmhstore.com");

        // Login
        driver.findElement(By.name("username")).sendKeys("Micky9026");
        driver.findElement(By.name("password")).sendKeys("Piyush@9026");
        driver.findElement(By.xpath("//button[text()='Login']")).click();

        Thread.sleep(3000);

        

        driver.quit();
    }
}