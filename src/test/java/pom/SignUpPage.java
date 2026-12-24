package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class SignUpPage {


    private WebDriverWait wait;
    private SoftAssert softAssert;
    private WebDriver driver;


    @FindBy(xpath = "(//input[@name='title'])[1]")
    private WebElement titleMrRadio;

    @FindBy(css = "#password")
    private WebElement passInput;

    @FindBy(css = "#first_name")
    private WebElement firstNameInput;

    @FindBy(css = "#last_name")
    private WebElement lastNameInput;

    @FindBy(css = "#address1")
    private WebElement addressInput;

    @FindBy(css = "#state")
    private WebElement stateInput;

    @FindBy(css = "#city")
    private WebElement cityInput;

    @FindBy(css = "#zipcode")
    private WebElement zipcodeInput;

    @FindBy(css = "#mobile_number")
    private WebElement mobileInput;

    @FindBy(xpath = "//button[text()='Create Account']")
    private WebElement createAccountBtn;

    @FindBy(xpath = "//b")
    private WebElement textOnSignUp;

    @FindBy(xpath = "//b")
    private WebElement textOnAccCreated;

    //constructor
    public SignUpPage(WebDriver driver){

        this.driver=driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.softAssert = new SoftAssert();
        PageFactory.initElements(driver,this);

    }

    public void fillRegistrationDetails(String password, String firstNamae,
                                        String lastname, String address,
                                        String state, String city, String zip, String mob){

        titleMrRadio.click();
        passInput.sendKeys(password);
        firstNameInput.sendKeys(firstNamae);
        lastNameInput.sendKeys(lastname);
        addressInput.sendKeys(address);
        stateInput.sendKeys(state);
        cityInput.sendKeys(city);
        zipcodeInput.sendKeys(zip);
        mobileInput.sendKeys(mob);
        createAccountBtn.click();
    }

    public void verifySignUp(){

        try {
            Assert.assertEquals(driver.getCurrentUrl().contains("/signup"),true,"url not match");

            wait.until(ExpectedConditions.visibilityOf(textOnSignUp));

            Assert.assertEquals(textOnSignUp.isDisplayed(),true,"not visibile");
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("sigup failed ; page not opened");
            throw new RuntimeException(e);
        }

    }

    public void accountCreated(String expectedUrl){

        try {
            wait.until(ExpectedConditions.urlContains(expectedUrl));
            Assert.assertTrue(driver.getCurrentUrl().contains(expectedUrl), "URL did not match");
            wait.until(ExpectedConditions.visibilityOf(textOnSignUp));

            Assert.assertEquals(textOnAccCreated.isDisplayed(),true,"not visibile");
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("account creation failed: page not opened");
            throw new RuntimeException(e);
        }

    }

    //https://www.automationexercise.com/signup
    //b


    //https://www.automationexercise.com/account_created
    //b
}
