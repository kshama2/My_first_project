package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class ViewProductPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions act;
    private SoftAssert softAssert;

    @FindBy(css = "#quantity")
    private WebElement qtyProduct;

    @FindBy(xpath = "//button[@type='button']")
    private WebElement addToCart;

    @FindBy(xpath = "//u[text()='View Cart']")
    private WebElement viewCartPr_view;

    //review
    @FindBy(css = "#name")
    private WebElement nameOfUinput;

    //review
    @FindBy(css = "#email")
    private WebElement userEmail;

    @FindBy(css = "#review")
    private WebElement reviewText;

    @FindBy(css = "#button-review")
    private WebElement review_submit;

    @FindBy(xpath = "//span[contains(text(),'Thank you for your review.')]")
    private WebElement reviewSuccessMsg;

    //constructor
    public ViewProductPage(WebDriver driver){
        this.driver = driver;
        this.act = new Actions(driver);
        this.softAssert = new  SoftAssert();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void qtyAddIncrease(String qty){
        try {
           WebElement input = wait.until(ExpectedConditions.visibilityOf(qtyProduct));
            input.clear();
            input.sendKeys(qty);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void addtoCart_fromPView(){
        try {
            wait.until(ExpectedConditions.visibilityOf(addToCart)).click();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void viewAddtoCart_fromPView(){
        try {
            wait.until(ExpectedConditions.visibilityOf(viewCartPr_view)).click();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    public void scrollToElemtn(WebElement x){
        try {
            act.scrollToElement(x).perform();
            act.scrollByAmount(0, 200).perform();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void nameOFuserInput(String name){
        try {
           scrollToElemtn(nameOfUinput);
           nameOfUinput.sendKeys(name);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    public void emailOfuser(String email){
        try {
            userEmail.sendKeys(email);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    public void reviewtextInput(String review){
        try {
            reviewText.sendKeys(review);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    public void reviewSubmitbtn(){
        try {
            review_submit.click();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    // ---------- STEP VERIFICATION: Product Details Page Loaded ----------
    public void verifyViewProductPage() {
        try {
            wait.until(ExpectedConditions.urlContains("/product_details/"));
            Assert.assertEquals(driver.getCurrentUrl().contains("/product_details/"), true, "Product details URL not matched");

            wait.until(ExpectedConditions.visibilityOf(qtyProduct));
            softAssert.assertEquals(qtyProduct.isDisplayed(), true, "Quantity box not visible");
            softAssert.assertAll();
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Product details page verification failed: page not opened");
        }
    }

    // ---------- MAIN VERIFICATION: Review Submitted ----------
    public void verifyReviewSuccess() {
        try {
            wait.until(ExpectedConditions.visibilityOf(reviewSuccessMsg));
            Assert.assertEquals(reviewSuccessMsg.isDisplayed(), true, "Review confirmation message not visible");
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Review submission failed: 'Thank you for your review.' did not appear!");
        }
    }
}
