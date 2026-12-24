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

public class LoginPage {


    private WebDriverWait wait;
    private SoftAssert softAssert;
    private WebDriver driver;

    //login input
    @FindBy(xpath = "(//input[@name='email'])[1]")
    private WebElement loginusername;

    @FindBy(xpath = "(//input[@name='password'])[1]")
    private WebElement loginPasswordInput;

    @FindBy(xpath = "//button[text()='Login']")
    private WebElement loginBtn;


    //signup
    @FindBy(xpath = "//input[@name='name']")
    private WebElement signupNameInput;

    @FindBy(xpath = "(//input[@name='email'])[2]")
    private WebElement signupEmailInput;

    @FindBy(xpath = "//button[text()='Signup']")
    private WebElement signupBtn;

    //constructor
    public LoginPage(WebDriver driver){

        this.driver=driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.softAssert = new SoftAssert();
        PageFactory.initElements(driver,this);

    }

    //method login
    public void login(String username, String password){
        try {

            loginusername.sendKeys(username);
            loginPasswordInput.sendKeys(password);

            loginBtn.click();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }

    }

    //method signUp
    public void startSignUp(String name, String email){

        try {
            signupNameInput.sendKeys(name);
            signupEmailInput.sendKeys(email);
            signupBtn.click();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }


    public void verifyLoginSuccess() {
        try {
            HomePage homePage = new HomePage(this.driver);

            homePage.verifyHomePage();
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Login failed: 'Logged in as' element did not appear!");
        }
    }

    public void verifyPage(){

        try {
            Assert.assertEquals(driver.getCurrentUrl().contains("/login"),true,"url not matches");

            wait.until(ExpectedConditions.visibilityOf(loginBtn));

            softAssert.assertEquals(loginBtn.isDisplayed(), true, " button not visible");

            softAssert.assertAll();
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Login failed: page not loaded");

            throw new RuntimeException(e);
        }

    }


}
