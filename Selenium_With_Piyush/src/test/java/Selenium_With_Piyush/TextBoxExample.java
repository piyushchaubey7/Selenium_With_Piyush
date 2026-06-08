package Selenium_With_Piyush;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextBoxExample {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        // Open website
        driver.get("https://www.google.com");

        // Find search box and enter text
        driver.findElement(By.name("q")).sendKeys("Selenium");

        // Wait for few seconds (just to see result)
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Close browser
        driver.quit();
    }
    /*
     *  Explanation
By.name("q") → locates Google search box
sendKeys("Selenium") → types text
Thread.sleep() → pause (only for demo)

=============================================================
 Best Practice (Very Important )

 Priority order:

ID (best)
Name
CSS Selector
XPath
Class (last option)
     */
}