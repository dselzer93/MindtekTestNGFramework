package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class DemoGuru99TelecomAccessPage {
    WebDriver driver;
    public DemoGuru99TelecomAccessPage(){
        driver = Driver.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(tagName = "h1")
    public WebElement accessDetails;

    @FindBy(tagName = "h3")
    public WebElement customerID;

}
