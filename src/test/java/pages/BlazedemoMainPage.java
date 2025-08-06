package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class BlazedemoMainPage {

    // Step 1 - Declare the driver
    WebDriver driver;

    // Step 2 - Create constructor of the page
    public BlazedemoMainPage() {

        // Step 3 - Initialize the driver
        driver = Driver.getDriver();

        // Step 4 - Use PageFactory to initialize all webelements
        PageFactory.initElements(driver, this);
    }

    // driver.findElement();
    @FindBy(name = "fromPort")
    // WebElement element =
    public WebElement fromPort;

    @FindBy(name = "toPort")
    public WebElement toPort;

    @FindBy(css = "input[type='submit']")
    public WebElement findFlightsBtn;
}
