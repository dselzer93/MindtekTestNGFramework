package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utilities.TestBase;

public class DemoGuru99Test extends TestBase {

    String ccNumTest = "1234567890123456";
    String badCCNum = "123456789012345";
    String cvvTest = "513";
    String monthTest = "5";
    String yearTest = "2028";
    String toyQty = "3";

    String telecomFName = "Decoda";
    String telecomLName = "Selzer";
    String telecomEmail = "testemail@fakeemail.com";
    String telecomAddress = "123 W Here St Nowhere IL 60000";
    String telecomTeleNum = "17731234567";

    @Test
    public void testCase1(){
        DemoGuru99LoginPage demoGuru99LoginPage = new DemoGuru99LoginPage();
        demoGuru99LoginPage.demoGuruLogin("dg99Email", "dg99Password");
        DemoGuru99MainPage demoGuru99MainPage = new DemoGuru99MainPage();
        Assert.assertEquals(demoGuru99MainPage.successMsg.getText(), "Successfully Logged in...");
    }

    @Test
    public void testCase2(){
        DemoGuru99LoginPage demoGuru99LoginPage = new DemoGuru99LoginPage();
        demoGuru99LoginPage.demoGuruLogin("dg99Email", "dg99Password");

        DemoGuru99MainPage demoGuru99MainPage = new DemoGuru99MainPage();
        demoGuru99MainPage.paymentGateway.click();

        DemoGuru99PaymentGatewayPage demoGuru99PaymentGatewayPage = new DemoGuru99PaymentGatewayPage();
        demoGuru99PaymentGatewayPage.buyNowBtn.click();

        DemoGuru99ProcessPaymentPage demoGuru99ProcessPaymentPage = new DemoGuru99ProcessPaymentPage();
        demoGuru99ProcessPaymentPage.cardNumber.sendKeys(ccNumTest);
        Select monthSelect = new Select(demoGuru99ProcessPaymentPage.month);
        Select yearSelect = new Select(demoGuru99ProcessPaymentPage.year);
        monthSelect.selectByValue(monthTest);
        yearSelect.selectByValue(yearTest);
        demoGuru99ProcessPaymentPage.cvvCode.sendKeys(cvvTest);
        demoGuru99ProcessPaymentPage.submitBtn.click();

        DemoGuru99GenOrderIDPage demoGuru99GenOrderIDPage = new DemoGuru99GenOrderIDPage();
        Assert.assertEquals(demoGuru99GenOrderIDPage.successMsg.getText(), "Payment successfull!");
    }

    @Test
    public void testCase3(){
        DemoGuru99LoginPage demoGuru99LoginPage = new DemoGuru99LoginPage();
        demoGuru99LoginPage.demoGuruLogin("dg99Email", "dg99Password");

        DemoGuru99MainPage demoGuru99MainPage = new DemoGuru99MainPage();
        demoGuru99MainPage.paymentGateway.click();

        DemoGuru99PaymentGatewayPage demoGuru99PaymentGatewayPage = new DemoGuru99PaymentGatewayPage();
        Select qtySelect = new Select(demoGuru99PaymentGatewayPage.quantity);
        qtySelect.selectByValue(toyQty);
        demoGuru99PaymentGatewayPage.closePopup.click();
        demoGuru99PaymentGatewayPage.buyNowBtn.click();

        DemoGuru99ProcessPaymentPage demoGuru99ProcessPaymentPage = new DemoGuru99ProcessPaymentPage();
        Assert.assertEquals(demoGuru99ProcessPaymentPage.totalPrice.getAttribute("value"), "60");
    }

    @Test
    public void testCase4(){
        DemoGuru99LoginPage demoGuru99LoginPage = new DemoGuru99LoginPage();
        demoGuru99LoginPage.demoGuruLogin("dg99Email", "dg99Password");

        DemoGuru99MainPage demoGuru99MainPage = new DemoGuru99MainPage();
        demoGuru99MainPage.paymentGateway.click();

        DemoGuru99PaymentGatewayPage demoGuru99PaymentGatewayPage = new DemoGuru99PaymentGatewayPage();
        demoGuru99PaymentGatewayPage.buyNowBtn.click();

        DemoGuru99ProcessPaymentPage demoGuru99ProcessPaymentPage = new DemoGuru99ProcessPaymentPage();
        demoGuru99ProcessPaymentPage.cardNumber.sendKeys(badCCNum);
        Select monthSelect = new Select(demoGuru99ProcessPaymentPage.month);
        Select yearSelect = new Select(demoGuru99ProcessPaymentPage.year);
        monthSelect.selectByValue(monthTest);
        yearSelect.selectByValue(yearTest);
        demoGuru99ProcessPaymentPage.cvvCode.sendKeys(cvvTest);
        demoGuru99ProcessPaymentPage.submitBtn.click();

        Alert alert = driver.switchTo().alert();
        Assert.assertEquals(alert.getText(), "Check card number is 16 digits!");
        alert.accept();

    }


    @Test
    public void testCase5() throws InterruptedException {
        DemoGuru99LoginPage demoGuru99LoginPage = new DemoGuru99LoginPage();
        demoGuru99LoginPage.demoGuruLogin("dg99Email", "dg99Password");

        DemoGuru99MainPage demoGuru99MainPage = new DemoGuru99MainPage();
        demoGuru99MainPage.telecomProject.click();

        DemoGuru99TelecomPage demoGuru99TelecomPage = new DemoGuru99TelecomPage();
        demoGuru99TelecomPage.addCustmrBtn.click();

        DemoGuru99TelecomAddCustmerPage demoGuru99TelecomAddCustmerPage = new DemoGuru99TelecomAddCustmerPage();
        demoGuru99TelecomAddCustmerPage.addCustomer(telecomFName,telecomLName,telecomEmail,telecomAddress,telecomTeleNum);

        DemoGuru99TelecomAccessPage demoGuru99TelecomAccessPage = new DemoGuru99TelecomAccessPage();
        Assert.assertTrue(!demoGuru99TelecomAccessPage.customerID.getText().isBlank());
    }
}
