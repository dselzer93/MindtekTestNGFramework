package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.ConfigReader;
import utilities.Driver;

public class DemoGuru99LoginPage {
    WebDriver driver;
    public DemoGuru99LoginPage(){
        driver = Driver.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "email")
    public WebElement emailAddress;

    @FindBy(id = "passwd")
    public WebElement password;

    @FindBy(id = "SubmitLogin")
    public WebElement loginBtn;

    public void demoGuruLogin(String usernameKey, String passwordKey) {
        driver.get(ConfigReader.getProperty("dg99URL"));
        emailAddress.sendKeys(ConfigReader.getProperty(usernameKey));
        password.sendKeys(ConfigReader.getProperty(passwordKey));
        loginBtn.click();
    }
}
