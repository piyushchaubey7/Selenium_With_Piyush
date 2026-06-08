package Manage_Method;

import org.openqa.selenium.Dimension;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program1 {
	
	public static void main(String[] arg)
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://piyushit.com");
		
		System.out.println(driver.getTitle());
		
		
		System.out.println(driver.getPageSource());
		
		System.out.println(driver.getCurrentUrl());
		
		
		
		// manage matheds
		
		
		driver.manage().window().maximize();
		
		
		driver.manage().window().maximize();
		
		driver.manage().window().fullscreen();
		
		
		Dimension d=driver.manage().window().getSize();
		
		System.out.println(d);
		System.out.println(d.height);
		
		System.out.println(d.width);
		
		
		
		
		
		driver.manage().window().minimize();
		
		
		
		
		Point point=driver.manage().window().getPosition();
		
		
		System.out.println(point.x);
		
		System.out.println(point.y);
		
		
		
		
		driver.manage().window().setPosition(new Point(200, 100));
		
		
		
		
		
		 driver.manage().window().setSize(new Dimension(1034,577));
		
		
		
		
		
	}

}
