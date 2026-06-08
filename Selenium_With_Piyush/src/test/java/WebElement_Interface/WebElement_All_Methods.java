package WebElement_Interface;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElement_All_Methods {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.facebook.com");

        // ================= ACTION METHODS =================

        WebElement email = driver.findElement(By.name("email"));
        email.sendKeys("test@gmail.com");   // sendKeys

        System.out.println("Tag Name: " + email.getTagName()); // getter
        System.out.println("Placeholder: " + email.getAttribute("placeholder")); // getter
        System.out.println("Displayed: " + email.isDisplayed()); // verification
        System.out.println("Enabled: " + email.isEnabled()); // verification

        email.clear(); // action

        // ================= CLICK + SUBMIT =================

        WebElement loginBtn = driver.findElement(By.xpath("//span[contains(text(),'Log in')]"));

        System.out.println("Button Text: " + loginBtn.getText()); // getter

        System.out.println("Size: " + loginBtn.getSize()); // Dimension
        System.out.println("Location: " + loginBtn.getLocation()); // Point

        Rectangle rect = loginBtn.getRect(); // Rectangle
        System.out.println("Rect Height: " + rect.getHeight());
        System.out.println("Rect Width: " + rect.getWidth());

        loginBtn.click(); // action

        // submit example (if form available)
        // loginBtn.submit();

        // ================= MULTIPLE ELEMENTS =================

        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total Links: " + links.size());

        // ================= CHECKBOX EXAMPLE =================

        // (Facebook page me direct checkbox may not exist always)
        // Example structure only:

        // WebElement checkbox = driver.findElement(By.id("remember"));
        // checkbox.click();
        // System.out.println(checkbox.isSelected());

        Thread.sleep(2000);

        driver.quit();
    }
}