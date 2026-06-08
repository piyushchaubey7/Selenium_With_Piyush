package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage {

    @FindBy(linkText = "Organizations")
    private WebElement organizationsLink;

    public void clickOrganizations() {
        organizationsLink.click();
    }
}