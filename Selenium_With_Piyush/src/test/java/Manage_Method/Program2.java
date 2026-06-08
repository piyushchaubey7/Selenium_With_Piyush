package Manage_Method;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.*;

import org.openqa.selenium.chrome.ChromeDriver;



public class Program2 {
	
	public static void main(String[] arg) throws InterruptedException
	{
		
		WebDriver driver =new ChromeDriver();
		
		driver.get("https://piyushit.com");
		
		driver.manage().window().maximize();
		
		
		driver.manage().window().minimize();
		
		
		driver.manage().window().fullscreen();
		
		
		
		Dimension d=driver.manage().window().getSize();
		
		System.out.println(d );
		
		System.out.println(d.height);
		System.out.println(d.width);
		
		
		Point p=driver.manage().window().getPosition();
		System.out.println(p);
		
		System.out.println(p.x);
		System.out.println(p.y);
		
		
		driver.manage().window().setPosition(new  Point(100,200) );
		
		
		driver.manage().window().setSize(new Dimension(1234,432));
		
		
		
		
		
		driver.findElement(By.name("Services")).click();
		
		driver.findElement(By.name("Projects")).click();
		
		driver.findElement(By.name("Team")).click();
		
		driver.findElement(By.name("Contact")).click();
		
		driver.findElement(By.name("name")).sendKeys("Pawan");
		
		driver.findElement(By.name("email")).sendKeys("Piyush90261824.gmail.com");
		
		driver.findElement(By.name("message")).sendKeys("Hello Piyush Chuabey");
		
		driver.findElement(By.xpath("//button[text()='Send Message'] ")).click();
		
		Thread.sleep(3000);
		
		
		
		
	}

}
