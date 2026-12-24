package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class ConfirmOrderPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private SoftAssert softAssert;

    @FindBy(xpath = "//h2[@class='title text-center']")
    private WebElement verifyOrder;

    //constructor ----------------------------------------------
    public ConfirmOrderPage(WebDriver driver){
        this.driver = driver;
        this.softAssert = new  SoftAssert();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    //methods -------------------------------------------------
    public String verifyOrder_method(){
        try{
          return  wait.until(ExpectedConditions.visibilityOf(verifyOrder)).getText();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    // ---------- MAIN VERIFICATION: Order Placed ----------
    public void verifyOrderConfirmation() {
        try {
            wait.until(ExpectedConditions.urlContains("/payment_done"));
            Assert.assertEquals(driver.getCurrentUrl().contains("/payment_done"), true, "Payment done URL not matched");

            String actualHeading = wait.until(ExpectedConditions.visibilityOf(verifyOrder)).getText().trim();
            softAssert.assertEquals(actualHeading.equalsIgnoreCase("ORDER PLACED!"), true,
                    "Expected 'ORDER PLACED!' but found '" + actualHeading + "'");
            softAssert.assertAll();
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Order confirmation failed: 'ORDER PLACED!' page not displayed!");
        }
    }


}
