package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class DemoGuru99TelecomAddCustmerPage {
    WebDriver driver;
    public DemoGuru99TelecomAddCustmerPage(){
        driver = Driver.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//label[@for='done']")
    public WebElement backgroundBtn;

    @FindBy(xpath = "//input[@id='fname']")
    public WebElement firstName;

    @FindBy(xpath = "//input[@id='lname']")
    public WebElement lastName;

    @FindBy(id = "email")
    public WebElement email;

    @FindBy(xpath = "//textarea[@id='message']")
    public WebElement address;

    @FindBy(xpath = "//input[@id='telephoneno']")
    public WebElement mobileNum;

    @FindBy(name = "submit")
    public WebElement submitBtn;

    public void addCustomer(String firstNameKey, String lastNameKey, String emailKey, String addressKey, String telephoneKey) throws InterruptedException {
        backgroundBtn.click();
        firstName.sendKeys(firstNameKey);
        lastName.sendKeys(lastNameKey);
        email.sendKeys(emailKey);
        address.sendKeys(addressKey);
        mobileNum.sendKeys(telephoneKey);
        Thread.sleep(10000);
        submitBtn.click();
    }
}
