package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.ConfigReader;
import utilities.Driver;

public class SaucedemoLoginPage {
    WebDriver driver;
    public  SaucedemoLoginPage(){
        driver = Driver.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "user-name")
    public WebElement username;

    @FindBy(id = "password")
    public WebElement password;

    @FindBy(id = "login-button")
    public WebElement loginBtn;

    @FindBy(xpath = "//div[@class='error-message-container error']/h3")
    public WebElement errorMessage;

    public void saucedemoLogin(String usernameKey, String passwordKey){
        driver.get(ConfigReader.getProperty("saucedemoURL"));
        username.sendKeys(ConfigReader.getProperty(usernameKey));
        password.sendKeys(ConfigReader.getProperty(passwordKey));
        loginBtn.click();
    }

}
