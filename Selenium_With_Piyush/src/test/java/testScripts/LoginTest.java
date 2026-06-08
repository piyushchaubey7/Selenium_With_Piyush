package testScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.FileUtility;
import objectRepository.LoginPage;

public class LoginTest {

    public static void main(String[] args) throws Exception {

        FileUtility fUtil = new FileUtility();

        String url = fUtil.getDataFromPropertyFile("url");
        String username = fUtil.getDataFromPropertyFile("username");
        String password = fUtil.getDataFromPropertyFile("password");

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get(url);

        LoginPage lp = new LoginPage(driver);
        lp.loginToApp(username, password);

        // driver.quit();
    }
}