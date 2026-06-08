package Selenium_With_Piyush;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterTest {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // Open website
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        driver.manage().window().maximize();

        // Click on Register link
        driver.findElement(By.linkText("Register")).click();

        Thread.sleep(2000);

        // Fill form
        driver.findElement(By.name("customer.firstName")).sendKeys("Piyush");
        driver.findElement(By.name("customer.lastName")).sendKeys("Chaubey");
        driver.findElement(By.name("customer.address.street")).sendKeys("Delhi");
        driver.findElement(By.name("customer.address.city")).sendKeys("Delhi");
        driver.findElement(By.name("customer.address.state")).sendKeys("Delhi");
        driver.findElement(By.name("customer.address.zipCode")).sendKeys("110001");
        driver.findElement(By.name("customer.phoneNumber")).sendKeys("9999999999");
        driver.findElement(By.name("customer.ssn")).sendKeys("1234");

        // Username & Password
        driver.findElement(By.name("customer.username")).sendKeys("piyush123");
        driver.findElement(By.name("customer.password")).sendKeys("12345");
        driver.findElement(By.name("repeatedPassword")).sendKeys("12345");

        // Click Register button
        driver.findElement(By.xpath("//input[@value='Register']")).click();

        Thread.sleep(3000);

        // Validation
        String text = driver.getPageSource();
        if(text.contains("Welcome")) {
            System.out.println("Registration Successful");
        } else {
            System.out.println("Registration Failed");
        }

        driver.quit();
    }
}