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

public class HomePage {

    private WebDriverWait wait;
    private WebDriver driver;
    private SoftAssert softAssert;

    @FindBy(css = "[href='/products']")
    private WebElement productModuleLink;

    @FindBy(css = "[href='#Men']")
    private WebElement category_filt;

    @FindBy(xpath = "//a[text()='Tshirts ']")
    private WebElement TshirtLink;

    @FindBy(xpath = "//a[contains(text(),'Logged in as')]")
    private WebElement loggedInUserLabel;

    //constructor
    public HomePage(WebDriver driver){

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.softAssert = new SoftAssert();
        PageFactory.initElements(driver, this);
    }

    //methods
    public void categorylink() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(category_filt)).click();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void TshirtFilterMethod() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(TshirtLink)).click();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }

    }

    public void ProductPageMethod() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(productModuleLink)).click();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void homeDispayed(){
        if(category_filt.isDisplayed()){
            System.out.println("home page open ");
        }
        else{
            System.out.println("not opened");
        }
    }

    public void verifyHomePage() {
        try {
            wait.until(ExpectedConditions.visibilityOf(loggedInUserLabel));
            Assert.assertEquals(loggedInUserLabel.isDisplayed(), true, "not visible");
            softAssert.assertEquals(category_filt.isDisplayed(),true,"not visible");
            softAssert.assertAll();

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Login failed: 'Logged in as' element did not appear!");
        }
    }

}
