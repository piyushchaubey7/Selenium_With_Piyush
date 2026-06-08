package Dropdown_ListBox;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownDemo{

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");
        
        Thread.sleep(500);

        // dropdown locate
        WebElement country = driver.findElement(By.id("country"));

        // Select class object
        Select sel = new Select(country);

        // select option
        sel.selectByVisibleText("India");

        System.out.println("Country Selected Successfully");

        driver.quit();
    }
}