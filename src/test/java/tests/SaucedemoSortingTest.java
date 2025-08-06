package tests;

import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.SaucedemoLoginPage;
import pages.SaucedemoMainPage;
import utilities.BrowserUtils;
import utilities.TestBase;

import java.io.IOException;

public class SaucedemoSortingTest extends TestBase {

    @Test(groups = {"regression", "saucedemo"})
    public void verifyPriceLowToHigh() throws IOException {
        SaucedemoLoginPage saucedemoLoginPage = new SaucedemoLoginPage();
        saucedemoLoginPage.saucedemoLogin("sdStandardUser", "sdPassword");

        SaucedemoMainPage saucedemoMainPage = new SaucedemoMainPage();
        BrowserUtils.selectByValue(saucedemoMainPage.sortingDropdown, "lohi");
        BrowserUtils.takeScreenshot("saucedemo");

        for(int i = 0; i < saucedemoMainPage.itemPrices.size()-1; i++){
            double priceLow = Double.parseDouble(saucedemoMainPage.itemPrices
                    .get(i)
                    .getText()
                    .substring(1)
            );
            double priceHigh = Double.parseDouble(saucedemoMainPage.itemPrices
                    .get(i+1)
                    .getText()
                    .substring(1)
            );
            System.out.println(priceLow + " is less than or equal to " + priceHigh);
            SoftAssert softAssert = new SoftAssert();
            softAssert.assertTrue(priceLow<=priceHigh);
            softAssert.assertAll();
        }
    }
}
