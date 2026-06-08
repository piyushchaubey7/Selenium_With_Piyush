package Selenium_With_Piyush;

import org.openqa.selenium.chrome.*;
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
public class Program1 {

	public static void main(String[] arg) throws InterruptedException
	{
		//WebDriver Driver =new ChromeDriver();
		WebDriver Driver1 =new EdgeDriver();
		
		Driver1.get("http://piyushit.com");
	    Driver1.manage().window().maximize();
	    Thread.sleep(10000);
		 
	}
}
