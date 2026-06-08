package Handling_Window;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.*;

public class Program2 {
	
	public static void main(String[] arg) throws InterruptedException
	{
		WebDriver  driver=new ChromeDriver();
		
		driver.get("https://automationwithpiyush.vercel.app/");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		String Pids=driver.getWindowHandle();
		
		driver.findElement(By.xpath("//button[contains(text(),'Connect Everywhere')]")).click();
		
		
		Set<String> Cids= driver.getWindowHandles();
		
		for(String i: Cids)	
		{
			driver.switchTo().window(i);
			String title= driver.getTitle();
			if(title.contains("LinkedIn"))
			{
				break;
				
			}
			
		}
		
		Thread.sleep(400);
		driver.close();
		
		
		driver.switchTo().window(Pids);
		Thread.sleep(400);
		driver.close();
		
		

		
	}

}
