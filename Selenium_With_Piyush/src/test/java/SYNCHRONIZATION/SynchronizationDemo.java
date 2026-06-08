package SYNCHRONIZATION;
import java.time.Duration;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SynchronizationDemo {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.facebook.com");

        driver.manage().window().maximize();

        // ================= 1. Thread.sleep() =================
        Thread.sleep(2000); // Hard wait (not recommended)

        // ================= 2. IMPLICIT WAIT =================
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        WebElement email = driver.findElement(By.id("email"));
        email.sendKeys("test@gmail.com");

        // ================= 3. EXPLICIT WAIT =================
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement loginBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.name("login"))
        );

        loginBtn.click();

        // Example: wait for title
        wait.until(ExpectedConditions.titleContains("Facebook"));

        System.out.println("Title: " + driver.getTitle());

        // ================= 4. FLUENT WAIT =================

        FluentWait<WebDriver> fwait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(2))
                .ignoring(Exception.class);

        WebElement element = fwait.until(new Function<WebDriver, WebElement>() {
            public WebElement apply(WebDriver driver) {
                return driver.findElement(By.id("email"));
            }
        });

        element.clear();
        element.sendKeys("fluentwait@gmail.com");

        System.out.println("Fluent Wait executed successfully");

        driver.quit();
    }
}