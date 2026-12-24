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

public class PaymentPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private SoftAssert softAssert;


    @FindBy(xpath = "//input[@name='name_on_card']")
    private WebElement nameOncartinput;

    @FindBy(xpath = "//input[@name='card_number']")
    private WebElement cardNumberInput;

    @FindBy(xpath = "//input[@name='cvc']")
    private WebElement CVSInput;

    @FindBy(xpath = "//input[@name='expiry_month']")
    private WebElement month_card_input;

    @FindBy(xpath = "//input[@name='expiry_year']")
    private WebElement year_ex;

    @FindBy(xpath = "//button[@id='submit']")
    private WebElement pay_cfm_btn;

    //constructor ----------------------------------------------
    public PaymentPage(WebDriver driver){
        this.driver = driver;
        this.softAssert = new SoftAssert();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    //methods -------------------------------------------------
    public void nameOnCart_Method(){
        try{
            wait.until(ExpectedConditions.visibilityOf(nameOncartinput)).sendKeys("amit kumar");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    public void cardNUmberInput_Method(){
        try{
            wait.until(ExpectedConditions.visibilityOf(cardNumberInput)).sendKeys("789456123012");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    public void CVCInput_method(){
        try{
            wait.until(ExpectedConditions.visibilityOf(CVSInput)).sendKeys("c342");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    public void month_card_input_method(){
        try{
            wait.until(ExpectedConditions.visibilityOf(month_card_input)).sendKeys("12");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    public void year_ex_method(){
        try{
            wait.until(ExpectedConditions.visibilityOf(year_ex)).sendKeys("2028");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    public void pay_cfm_btn_method(){
        try{
            wait.until(ExpectedConditions.visibilityOf(pay_cfm_btn)).click();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    // ---------- STEP VERIFICATION: Payment Page Loaded ----------
    public void verifyPaymentPage() {
        try {
            wait.until(ExpectedConditions.urlContains("/payment"));
            Assert.assertEquals(driver.getCurrentUrl().contains("/payment"), true, "Payment URL not matched");

            wait.until(ExpectedConditions.visibilityOf(nameOncartinput));
            softAssert.assertEquals(nameOncartinput.isDisplayed(), true, "Name on card input not visible");
            softAssert.assertAll();
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Payment page verification failed: page not opened");
        }
    }


}
