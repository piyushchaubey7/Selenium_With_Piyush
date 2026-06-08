package Advanced;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class LoginTestt {

    @Test
    public void login() {

        System.out.println("Login Successful");
        
       // Reporter.log("Hey there",true);

    }
    @Test
    public void logout()
    {
    	
    	System.out.println("Logout Successful");
    	Assert.assertTrue(false);
    }
    @Test
    public void case1()
    {
    	System.out.println("hello");
    }
}