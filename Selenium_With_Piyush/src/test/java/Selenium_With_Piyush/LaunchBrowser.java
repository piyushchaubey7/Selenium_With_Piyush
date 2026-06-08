package Selenium_With_Piyush;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser {
    public static void main(String[] args) {

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Open website
        driver.get("https://www.google.com");

        // Maximize window
        driver.manage().window().maximize();
    }
    
    /*
     * 🔍 Explanation
WebDriver driver = new ChromeDriver(); → Opens Chrome
driver.get() → Opens URL
maximize() → Full screen
     */
}