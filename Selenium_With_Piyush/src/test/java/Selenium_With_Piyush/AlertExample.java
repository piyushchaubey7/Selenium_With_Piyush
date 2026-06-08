package Selenium_With_Piyush;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertExample {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        // Click button to open alert
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

        Thread.sleep(2000);

        // Switch & accept alert
        driver.switchTo().alert().accept();

        driver.quit();
    }
    /*
     *: How to handle alert?
      : driver.switchTo().alert().accept();
     */
}