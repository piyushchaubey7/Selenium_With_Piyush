package Handling_Window;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program1 {
	
	public static void main(String[] arg) throws InterruptedException
	{
	
		WebDriver  Driver=new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Driver.get("https:/fb.com");
		
		String PID = Driver.getWindowHandle();
		
		
		Driver.findElement(By.linkText("Meta Pay")).click();
		
		
	   Set<String> CIDs= Driver.getWindowHandles();
	   
	   
	   for(String i:CIDs) {
		   
		   Driver.switchTo().window(i);
		   
		  String title= Driver.getTitle();
		  
		  if(title.contains("Pay"))
		  {
			  break;
			  
		  }
		   
	   }
	   
	   Thread.sleep(200);
	   Driver.close();
	   
	   
	   Driver.switchTo().window(PID);
	   
	   Thread.sleep(200);
	   Driver.close();
	   
	   
	   
	   
		
		
		
	}
	

}
