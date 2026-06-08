package Selenium_With_Piyush;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


import java.time.LocalDate;


public class phm1 {
	
	public static void main(String[] arg) throws InterruptedException
	{
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("http://pmhstore.com");
		
		
		System.out.println("=======================================");
		
		System.out.println(driver.getTitle());
		
		System.out.println("============================================");
		
		System.out.println(driver.getPageSource());
		
		System.out.println("====================================");
		
		
		System.out.println(driver.getCurrentUrl());
		
		
		
		driver.manage().window().maximize();
		
		
		driver.findElement(By.name("username")).sendKeys("Micky9026");
		
		driver.findElement(By.name("password")).sendKeys("Piyush@9026");
		
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		
		
		Thread.sleep(2000);
		
		
		driver.findElement(By.linkText("➕ Add Medicine")).click();
		
		driver.findElement(By.linkText("💊 Medicines")).click();
		
		driver.findElement(By.linkText("📦 Stock")).click();
		
		driver.findElement(By.linkText("📜 History")).click();
		
		driver.findElement(By.linkText("👥 Party Summary")).click();
		
		driver.findElement(By.linkText("💰 Payment History")).click();
		
		driver.findElement(By.linkText("📝 Orders")).click();
		
	
		driver.findElement(By.linkText("➕ Add Medicine")).click();
//========================================================================================================================
		driver.findElement(By.name("bill_no")).sendKeys("123");
		Select bill = new Select(driver.findElement(By.name("bill_type")));

		// kisi ek method se select karo
		bill.selectByVisibleText("Challan");
		
//===================================================================================================
		
		LocalDate todayDate = LocalDate.now();

		// format define karo
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		// convert karo
		String today = todayDate.format(formatter);

		// use in selenium
		driver.findElement(By.id("bill_date")).sendKeys(today);
		
//===================================================================================
		
		Select Partyname = new Select(driver.findElement(By.name("party_name")));

		// kisi ek method se select karo
		Partyname.selectByVisibleText("Challan");
		
		driver.quit();
		
//
		
		
		
		
		
		Thread.sleep(2000);
		
	}

}
