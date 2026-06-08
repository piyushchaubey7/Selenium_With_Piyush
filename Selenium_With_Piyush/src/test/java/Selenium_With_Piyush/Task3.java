package Selenium_With_Piyush;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;




public class Task3 {
	
	public static void main(String[] arg) throws InterruptedException
	{
		WebDriver Driver=new ChromeDriver();
	
		Driver.get("https://pmhstore.com");
		Thread.sleep(3000);
		
		Driver.findElement(By.name("username")).sendKeys("Micky9026");;
		Driver.findElement(By.name("password")).sendKeys("Piyush@9026");
		Driver.findElement(By.xpath("//button[text()='Login']")).click();
		Thread.sleep(3000);
		
		 String text = Driver.getTitle();
		 System.out.println(text);
	        if(text.contains("PMH")) {
			System.out.println("Login Succefully");
			
		}
		else
		{
			System.out.println("Faild ");
		}
		Driver.quit();
		
	
	}

}
