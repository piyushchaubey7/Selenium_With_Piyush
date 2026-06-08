package Selenium_With_Piyush;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;


public class AKTU {
	
	


	    public static void main(String[] args) throws InterruptedException {

	        // Launch Chrome
	        WebDriver driver = new ChromeDriver();

	        // Open AKTU Login Page
	        driver.get("https://erp.aktu.ac.in/login.aspx");

	        // Maximize window
	        driver.manage().window().maximize();

	        // Wait for page load
	        Thread.sleep(3000);

	        // Enter Username
	        driver.findElement(By.id("txtUserId")).sendKeys("your_username");

	        // Enter Password
	        driver.findElement(By.id("txtPassword")).sendKeys("your_password");

	        // 🔴 CAPTCHA manual solve ke liye wait
	        System.out.println("👉 Please solve CAPTCHA manually...");
	        Thread.sleep(20000); // 20 sec wait

	        // Click Login button
	        driver.findElement(By.id("btnLogin")).click();

	        // Wait after login
	        Thread.sleep(5000);

	        // Close browser
	        driver.quit();
	    }
	}

