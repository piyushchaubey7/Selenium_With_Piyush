package Advanced;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {

    public static void main(String[] args) throws Exception {
    	// File ka path
    	FileInputStream fis =
    		    new FileInputStream("./src/test/resources/config.properties");

        Properties prop = new Properties();

        prop.load(fis);

        String url = prop.getProperty("url");

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(url);
    }
}