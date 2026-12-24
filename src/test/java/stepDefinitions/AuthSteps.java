package stepDefinitions;

import driverSetUp.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import pom.HomePage;
import pom.LoginPage;
import pom.SignUpPage;

import static driverSetUp.DriverFactory.driver;


public class AuthSteps {

    private HomePage homePage;
    private LoginPage loginPage;
    private SignUpPage signUpPage;

    @Given("I launch the browser and navigate to {string}")
    public void openUrl(String url) {
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        signUpPage = new SignUpPage(driver);
        driver.get(url);
    }


    @When("I fill registration details with password {string}, first name {string}, last name {string}, address {string}, state {string}, city {string}, zip {string}, and mobile {string}")
    public void i_fill_registration_details(String pass, String fn, String ln, String addr, String state, String city, String zip, String mob) {
        signUpPage.fillRegistrationDetails(pass, fn, ln, addr, state, city, zip, mob);
    }

    @Then("the account created page should be displayed with URL containing {string}")
    public void verifyAccountCreate(String url) {
        signUpPage.accountCreated(url);
    }

    @When("I click on the Signup \\/ Login link")
    public void loginUser() {
        driver.findElement(By.cssSelector("a[href='/login']")).click();
        loginPage.verifyPage();
    }

    @When("I enter valid email {string} and password {string}")
    public void addCredentials(String email,String Password){

        loginPage.login( email, Password);

    }
    @Then("the user dashboard should open showing Logged in user")
    public void verifyHomepage(){

        homePage.verifyHomePage();

    }
    @When("I click the Login button")
    public void clickLogin() {
        // Already clicked inside loginPage.login()
    }

    @Given("I am logged in with valid credentials")
    public void loginWithValidCredentials() {
        driver.findElement(By.cssSelector("a[href='/login']")).click();
        loginPage.verifyPage();
        String username = DriverFactory.environmentConfig.getUsername();
        String password = DriverFactory.environmentConfig.getPassword();
        loginPage.login(username, password);
        homePage.verifyHomePage();
    }

    @When("I sign up with name {string} and unique email")
    public void signUpWithUniqueEmail(String name) {
        String uniqueEmail = "amit_" + System.currentTimeMillis() + "@mail.com";
        loginPage.startSignUp(name, uniqueEmail);
        signUpPage.verifySignUp();
    }

}
