package Handling_Frame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program {

    public static void main(String[] args) throws InterruptedException {

        // Launch Browser
        WebDriver driver = new ChromeDriver();

        // Open Website
        driver.get("https://automationwithpiyush.vercel.app/");

        // Maximize Window
        driver.manage().window().maximize();

        // Implicit Wait
        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(200)); 
        
        Thread.sleep(400);

        // Click on Surgical Suite
        driver.findElement(
        By.partialLinkText("Surgical"))
        .click();

        // Click on Handling Frames
        driver.findElement(
        By.xpath("//h3[text()='Handling Frames']"))
        .click();

        // Wait for 3 seconds
        Thread.sleep(3000);

        // Close Browser
        driver.quit();
    }
}