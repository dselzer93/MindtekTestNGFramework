package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

import javax.swing.*;

public class DemoGuru99TelecomPage {
    WebDriver driver;
    public DemoGuru99TelecomPage(){
        driver = Driver.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//*[@id=\"one\"]/div/div[1]/div[1]/h3/a")
    public WebElement addCustmrBtn;

}
