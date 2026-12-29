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

public class CartPage {

    // helllo this new line 29 - decebber



    private WebDriver driver;
    private WebDriverWait wait;
    private SoftAssert softAssert;

    @FindBy(css = "#product-1")
    private WebElement addedCartVerify;

    @FindBy(xpath = "//a[@class='cart_quantity_delete']")
    private WebElement DeleteProdu_cart;

    @FindBy(xpath = "//tbody")
    private WebElement AllAddToCartP;

    //proceed to buy
    @FindBy(xpath = "//a[text()='Proceed To Checkout']")
    private WebElement proceedBuyBtn;

    @FindBy(xpath = "//a[text()='Place Order']")
    private WebElement placeOrderBtn;

    @FindBy(xpath = "//a[@href='/product_details/1']")
    private WebElement productNameIncart;


    //constructor
    public CartPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.softAssert = new  SoftAssert();
        PageFactory.initElements(driver, this);
    }

    //added cart product
    public String getVerifyAddedProduct1(){
        try{
            return  wait.until(ExpectedConditions.visibilityOf(addedCartVerify)).getText();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    // delete product from cart
    public void deleteProductCart_method(){
        try{
            wait.until(ExpectedConditions.elementToBeClickable(DeleteProdu_cart)).click();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    // verify delete product not visible
    public void getVerifyDeleteProCart_method() {
        try {
            boolean isVisible = wait.until(ExpectedConditions.invisibilityOf(addedCartVerify));

            Assert.assertEquals(isVisible,true,"product is still there");

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public String AllCartProducts(){
        try {
            return wait.until(ExpectedConditions.elementToBeClickable(AllAddToCartP)).getText();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void proceedToChekc_method(){
        try{
            wait.until(ExpectedConditions.elementToBeClickable(proceedBuyBtn)).click();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    public void placeOrderbtn_method(){
        try{
            wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn)).click();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    //----------verify page -------------------
    public void verifyCartPage(){

        try {
            wait.until(ExpectedConditions.urlContains("/view_cart"));
            Assert.assertEquals(driver.getCurrentUrl().contains("/view_cart"), true, "url not matches");

            wait.until(ExpectedConditions.visibilityOf(AllAddToCartP));
            softAssert.assertEquals(AllAddToCartP.isDisplayed(), true, " carts are not visible");

            softAssert.assertAll();
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("cart page verification failed ");
            throw new RuntimeException(e);
        }
    }

    //---------checkout verification ---------------
    public void verifyCheckOutPage(){

        try {
            wait.until(ExpectedConditions.urlContains("/checkout"));
            Assert.assertEquals(driver.getCurrentUrl().contains("/checkout"), true, "url not matches");

            wait.until(ExpectedConditions.visibilityOf(placeOrderBtn));
            softAssert.assertEquals(placeOrderBtn.isDisplayed(), true, " Place Order button not visible ");

            softAssert.assertAll();
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Checkout page verification failed: page not opened ");
            throw new RuntimeException(e);
        }
    }


    public void verifyProductCart(String expectedText){  //product name from product page

        try {
            String productName = wait.until(ExpectedConditions.visibilityOf(productNameIncart)).getText();
            Assert.assertEquals(productName.contains(expectedText), true, "Expected " + expectedText + " in cart, but found:" + productName);

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Cart verification failed: '" + expectedText + "' not found in cart!");
            throw new RuntimeException(e);
        }
    }



}
