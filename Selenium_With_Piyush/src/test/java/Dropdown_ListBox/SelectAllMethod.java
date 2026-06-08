package Dropdown_ListBox;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.Select;

public class SelectAllMethod {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");
        
        Thread.sleep(4000);

        WebElement country = driver.findElement(By.id("country"));

        Select sel = new Select(country);

        // ================= 1. selectByIndex =================
        sel.selectByIndex(2);

        // ================= 2. selectByValue =================
        sel.selectByValue("canada");

        // ================= 3. selectByVisibleText =================
        sel.selectByVisibleText("India");
        
        Thread.sleep(4000);

        // ================= 4. getOptions =================
        List<WebElement> options = sel.getOptions();

        System.out.println("All Options:");

        for (WebElement opt : options) {
            System.out.println(opt.getText());
        }

        // ================= 5. firstSelectedOption =================
        WebElement first = sel.getFirstSelectedOption();
        System.out.println("First Selected: " + first.getText());

        // ================= 6. isMultiple =================
        System.out.println("Is MultiSelect: " + sel.isMultiple());

        driver.quit();
    }
}