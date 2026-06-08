package Selenium_With_Piyush;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;


public class Program5 {
	
	
	public static void main(String[] arg) throws InterruptedException {
		WebDriver Driver =new ChromeDriver();
		Driver.get("http://pmhstore.com");
		Thread.sleep(10000);
		
		System.out.println(Driver.getTitle());
	}

}