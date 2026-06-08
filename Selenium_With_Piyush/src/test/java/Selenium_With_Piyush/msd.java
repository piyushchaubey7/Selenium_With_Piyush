package Selenium_With_Piyush;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class msd {
	
	public  static void main(String[] arg) throws InterruptedException
	{
		WebDriver  driver=new ChromeDriver();
		
		driver.get("https://msd.piyushit.com");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Register")).click();
		
		driver.findElement(By.name("name")).sendKeys("Piyush chaubey");
		
		driver.findElement(By.name("email")).sendKeys("Piyush123@gmail.com");
		
		driver.findElement(By.name("password")).sendKeys("Piyush123");
		
		driver.findElement(By.xpath("//button[text()='Create Seller Account']")).click();
		
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//button[text()='Login here']")).click();
		
		driver.findElement(By.name("email")).sendKeys("Piyush123@gmail");;
		
		driver.findElement(By.name("password")).sendKeys("Piyush123");
		
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		
		Thread.sleep(1000);
		
		driver.quit();
	}

}
