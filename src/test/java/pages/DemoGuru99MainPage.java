package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.ConfigReader;
import utilities.Driver;

public class DemoGuru99MainPage {
    WebDriver driver;
    public DemoGuru99MainPage(){
        driver = Driver.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(tagName = "h3")
    public WebElement successMsg;

    @FindBy(xpath = "//*[@id='navbar-brand-centered']/ul/li[7]/a")
    public WebElement paymentGateway;

    @FindBy(xpath = "//*[@id='navbar-brand-centered']/ul/li[6]/a")
    public WebElement telecomProject;
}
