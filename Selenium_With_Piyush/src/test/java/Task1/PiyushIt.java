package Task1;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;

public class PiyushIt {
	
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("http://piyushit.com");
		driver.manage().window().maximize();
		
		List<WebElement> navItems = driver.findElements(By.className("nav-item"));
		System.out.println("Total nav items: " + navItems.size());
		
		Thread.sleep(2000);

	
		driver.findElement(By.linkText("Services")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.linkText("Projects")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.linkText("Team")).click();
		Thread.sleep(2000);
		
	
		/*WebElement contact = driver.findElement(By.linkText("Contact"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", contact);
		Thread.sleep(2000);
		
		contact.click();
		Thread.sleep(2000);
		*/
		driver.findElement(By.linkText("Contact")).click();
		
		driver.findElement(By.name("name")).sendKeys("Pawan Chaubey");
		driver.findElement(By.name("email")).sendKeys("piyush@example.com");
		driver.findElement(By.name("message")).sendKeys("Hello Piyush Chaubey");
		
		Thread.sleep(2000);
		
	
		driver.findElement(By.xpath("//button[text()='Send Message']")).click();
		
		Thread.sleep(3000);
		
		driver.quit();
	}
}