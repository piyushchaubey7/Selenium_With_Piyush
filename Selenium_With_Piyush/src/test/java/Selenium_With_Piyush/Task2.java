package Selenium_With_Piyush;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 {

		public static void main(String[]  arg) throws InterruptedException
		{
			WebDriver Driver=new ChromeDriver();
			
			Driver.get("http://Youtube.com");;
			Thread.sleep(3000);
			
			Driver.findElement(By.name("search_query")).sendKeys("Lat lag jaegi"+Keys.ENTER);
			
			Driver.findElement(By.xpath("(//ytd-video-renderer//a[@id='thumbnail'])[1]")).click();
			Thread.sleep(3000);
			
			Driver.quit();
			
		}
}
