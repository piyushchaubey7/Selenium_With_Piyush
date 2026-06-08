package Selenium_With_Piyush;
import  org.openqa.selenium.*;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
public class piyushit1 {
	
	public static void main(String[] arg)
	{
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://piyushit.com");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Services")).click();
		driver.findElement(By.linkText("Projects")).click();
		driver.findElement(By.linkText("Team")).click();
		
	}

}
