package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class DemoGuru99PaymentGatewayPage {
    WebDriver driver;
    public DemoGuru99PaymentGatewayPage(){
        driver = Driver.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "quantity")
    public WebElement quantity;

    @FindBy(xpath = "//*[@id='three']/div/form/div/div[8]/ul/li/input")
    public WebElement buyNowBtn;

    @FindBy(xpath = "//div[@id='cbox']//div[@class='cb-close']")
    public WebElement closePopup;


}
