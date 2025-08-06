package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class DemoGuru99ProcessPaymentPage {
    WebDriver driver;
    public DemoGuru99ProcessPaymentPage(){
        driver = Driver.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "prices")
    public WebElement totalPrice;

    @FindBy(id = "card_nmuber")
    public WebElement cardNumber;

    @FindBy(id = "month")
    public WebElement month;

    @FindBy(id = "year")
    public WebElement year;

    @FindBy(id = "cvv_code")
    public WebElement cvvCode;

    @FindBy(xpath = "//input[@name='submit']")
    public WebElement submitBtn;
}
