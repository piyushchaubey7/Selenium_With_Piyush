package Selenium_With_Piyush;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class Task1 {
	
	public static  void main(String[] arg) throws InterruptedException
	{
		WebDriver Driver=new ChromeDriver();
		Driver.get("http://Google.com");
		Thread.sleep(3000);

		Driver.findElement(By.name("q"))
		      .sendKeys("Selenium Tutorial" + Keys.ENTER);

		Thread.sleep(3000);

		// Click first result
		Driver.findElement(By.xpath("(//h3)[1]")).click();
}
}