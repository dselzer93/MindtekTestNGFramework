package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.BlazedemoFlightsPage;
import pages.BlazedemoMainPage;
import pages.BlazedemoPurchasePage;
import utilities.ConfigReader;
import utilities.RetryFailedTests;
import utilities.TestBase;

public class BlazedemoCitiesTest extends TestBase {

    String fromCity = "Boston";
    String toCity = "Rome";

    @Test(groups = {"regression", "smoke", "blazedemo", "positive"})
    public void verifyCities() {
        BlazedemoMainPage blazedemoMainPage = new BlazedemoMainPage();
        driver.get(ConfigReader.getProperty("blazedemoURL"));

        Select fromPortSelect = new Select(blazedemoMainPage.fromPort);
        Select toPortSelect = new Select(blazedemoMainPage.toPort);

        fromPortSelect.selectByValue(fromCity);
        toPortSelect.selectByValue(toCity);
        blazedemoMainPage.findFlightsBtn.click();

        WebElement findFlightMessage = driver.findElement(By.tagName("h3")); //Flights from Boston to Rome:
        Assert.assertEquals(findFlightMessage.getText(), "Flights from Boston to Rome:");
    }

    @Test(groups = {"regression", "blazedemo"}, retryAnalyzer = RetryFailedTests.class)
    public void verifyFlightInfo() {
        driver.get(ConfigReader.getProperty("blazedemoURL"));
        BlazedemoMainPage blazedemoMainPage = new BlazedemoMainPage();
        Select fromPortSelect = new Select(blazedemoMainPage.fromPort);
        Select toPortSelect = new Select(blazedemoMainPage.toPort);
        fromPortSelect.selectByValue(fromCity);
        toPortSelect.selectByValue(toCity);
        blazedemoMainPage.findFlightsBtn.click();

        BlazedemoFlightsPage blazedemoFlightsPage = new BlazedemoFlightsPage();
        String expectedAirline = blazedemoFlightsPage.airline.getText();
        String expectedFlightNum = blazedemoFlightsPage.flightNum.getText();
        String expectedPrice = blazedemoFlightsPage.price.getText();
        blazedemoFlightsPage.chooseFlightBtn.click();

        BlazedemoPurchasePage blazedemoPurchasePage = new BlazedemoPurchasePage();
        String actualAirline = blazedemoPurchasePage.airline.getText().split(": ")[1];
        String actualFlightNum = blazedemoPurchasePage.flightNum.getText().split(": ")[1];
        ;
        String actualPrice = blazedemoPurchasePage.price.getText().split(": ")[1];
        ;

        // Hard Assert stops execution after the first AssertionError (failure)
//        Assert.assertEquals(actualAirline, expectedAirline);
//        Assert.assertEquals(actualFlightNum, expectedFlightNum);
//        Assert.assertEquals(actualPrice, expectedPrice);

        // Soft Assert does not stop the execution after AssertionErrors
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(actualAirline, expectedAirline);
        softAssert.assertEquals(actualFlightNum, expectedFlightNum);
        softAssert.assertEquals(actualPrice, expectedPrice);
        // assertAll works as just one hard assertion
        softAssert.assertAll();
    }
}
