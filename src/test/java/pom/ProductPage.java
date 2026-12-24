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

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private SoftAssert softAssert;

    @FindBy(css = "[id='submit_search']")
    private WebElement searchBtn;

    @FindBy(css = "[name='search']")
    private WebElement searchBar;

    @FindBy(xpath = "//h2[@class='title text-center']")
    private WebElement categoryLabel;

    @FindBy(xpath = "//a[@data-product-id='1']")
    private WebElement FirstProduct1;

    @FindBy(xpath = "//u[text()='View Cart']")
    private WebElement viewCartPopupLink;

    @FindBy(css = "[href='/product_details/1']")
    private WebElement viewProductDetail;

    @FindBy(xpath = "//button[text()='Continue Shopping']")
    private WebElement continueShoping;


    @FindBy(xpath = "//a[@data-product-id='2']")
    private WebElement SecondProduct2;

    @FindBy(xpath = "(//div[@class='productinfo text-center']/p)[1]")
    private WebElement productName;


    //constructor
    public ProductPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.softAssert = new SoftAssert();
        PageFactory.initElements(driver, this);
    }
    //methods
    public String categoryLabelMethod(){
        try {
            return  wait.until(ExpectedConditions.visibilityOf(categoryLabel)).getText();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    //search product
    public void searchProductMethod(String product){
        try {
            wait.until(ExpectedConditions.elementToBeClickable(searchBar)).sendKeys(product);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void searchBtnMethod(){
        try {
            wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    //add to cart
    public void FirstProduct_method(){
        try {
            wait.until(ExpectedConditions.elementToBeClickable(FirstProduct1)).click();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    //pop up
    public void clickViewCartOnPopup() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(viewCartPopupLink)).click();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    //view product
    public void ViewProduct_method(){
        try{
            wait.until(ExpectedConditions.visibilityOf(viewProductDetail)).click();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    public void SecondProduct_method(){
        try {
            wait.until(ExpectedConditions.elementToBeClickable(SecondProduct2)).click();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void continueShopPopup(){
        try {
            wait.until(ExpectedConditions.elementToBeClickable(continueShoping)).click();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public String productName_M(){
        try {
           return wait.until(ExpectedConditions.visibilityOf(productName)).getText();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    // ---------- STEP VERIFICATION 1: Products Page Loaded ----------
    public void verifyProductsPage() {
        try {
            wait.until(ExpectedConditions.urlContains("/products"));
            Assert.assertEquals(driver.getCurrentUrl().contains("/products"), true, "Products URL not matched");

            wait.until(ExpectedConditions.visibilityOf(searchBar));
            softAssert.assertEquals(searchBar.isDisplayed(), true, "Search bar not visible");
            softAssert.assertAll();
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Products page verification failed: page not opened");
        }
    }

    // ---------- STEP VERIFICATION 2: Add to Cart Modal ----------
    public void verifyAddedModal() {
        try {
            wait.until(ExpectedConditions.visibilityOf(viewCartPopupLink));
            Assert.assertEquals(viewCartPopupLink.isDisplayed(), true, "View Cart popup link not visible");
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Add to cart modal verification failed: popup not appeared");
        }
    }

    // ---------- MAIN VERIFICATION: Category / Search Heading ----------
    public void verifyHeading(String expectedHeading) { //label
        try {
            String actualHeading = wait.until(ExpectedConditions.visibilityOf(categoryLabel))
                    .getText()
                    .replaceAll("\\s+", " ")
                    .trim();

            Assert.assertEquals(
                    actualHeading.equalsIgnoreCase(expectedHeading.replaceAll("\\s+", " ").trim()),
                    true,
                    "Expected heading '" + expectedHeading + "' but found '" + actualHeading + "'"
            );
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Heading verification failed: expected '" + expectedHeading + "'");
        }
    }

}
