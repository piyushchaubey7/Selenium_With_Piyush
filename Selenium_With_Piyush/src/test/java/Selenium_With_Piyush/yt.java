package Selenium_With_Piyush;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class yt {
	
	public static void main(String[] arg) throws InterruptedException  
	{
		
		WebDriver  Driver=new ChromeDriver();
		Driver.get("http://youtube.com");
		
		Thread.sleep(3000);
		Driver.findElement(By.name("search_query")).sendKeys("bhojpuri song "+Keys.ENTER);
		 
	        
	        Thread.sleep(5000);

	        // Click first video
	        Driver.findElement(By.xpath("(//ytd-video-renderer//a[@id='thumbnail'])[1]"))
	              .click();

	        Thread.sleep(10000);

	        
	        Driver.quit();
		
		
	}

}
