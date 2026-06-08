package Selenium_With_Piyush;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTitleExample {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        // Open website
        driver.get("https://www.google.com");

        // Get title
        String title = driver.getTitle();

        // Print title
        System.out.println("Page Title: " + title);

        // Close browser
        driver.quit();
    }
}