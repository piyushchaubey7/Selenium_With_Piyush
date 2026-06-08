package tests;

import Base.BaseClass;
import pages.LoginPage;

public class LoginTest extends BaseClass {

    public static void main(String[] args) throws InterruptedException {

        LoginTest test = new LoginTest();

        test.openBrowser();

        LoginPage lp = new LoginPage(test.driver);
        lp.loginToApp("admin", "Tiger");

        Thread.sleep(500);
         test.closeBrowser();
    }
}