package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pom.CartPage;
import pom.HomePage;
import pom.ProductPage;
import pom.ViewProductPage;

import java.time.Duration;

import static driverSetUp.DriverFactory.driver;


public class CartSteps {

    private HomePage homePage;
    private ProductPage productPage;
    private ViewProductPage viewProductPage;
    private CartPage cartPage;
    private WebDriverWait wait;
    private String addedProductName;

    private void initPages() {
        homePage = new HomePage(driver);
        productPage = new ProductPage(driver);
        viewProductPage = new ViewProductPage(driver);
        cartPage = new CartPage(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @When("I click Add to cart on the first product")
    public void clickAddToCartFirstProduct() {
        initPages();
        addedProductName = productPage.productName_M();
        productPage.FirstProduct_method();
        productPage.verifyAddedModal();
    }

    @When("I click View Cart on the confirmation popup")
    public void clickViewCartPopup() {
        productPage.clickViewCartOnPopup();
    }

    @Then("the added product should be present in the cart section")
    public void verifyProductPresentInCart() {
        cartPage.verifyCartPage();
        cartPage.verifyProductCart(addedProductName);
    }

    @Given("I have a product added in the cart")
    public void addProductPrecondition() {
        initPages();
        homePage.ProductPageMethod();
        productPage.FirstProduct_method();
        productPage.continueShopPopup();
    }

    @When("I open the Cart page")
    public void openCartPage() {
        initPages();
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/view_cart']"))).click();
        cartPage.verifyCartPage();
    }

    @When("I delete the first product from the cart list")
    public void deleteFirstProductFromCart() {
        cartPage.deleteProductCart_method();
    }

    @Then("the deleted product should be removed from the cart")
    public void verifyProductRemovedFromCart() {
        cartPage.getVerifyDeleteProCart_method();
    }

    @When("I set the quantity to {string}")
    public void setProductQuantity(String qty) {
        initPages();
        viewProductPage.qtyAddIncrease(qty);
    }

    @When("I click Add to cart and open View Cart")
    public void addToCartAndOpenViewCart() {
        viewProductPage.addtoCart_fromPView();
        viewProductPage.viewAddtoCart_fromPView();
    }

    @Then("the product should be visible in the cart with quantity {string}")
    public void verifyProductQuantityInCart(String expectedQty) {
        cartPage.verifyCartPage();
        String actualQty = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//tr[@id='product-1']//td[@class='cart_quantity']/button"))).getText().trim();
        Assert.assertEquals(actualQty, expectedQty, "Quantity mismatch in cart!");
    }

    @When("I add {int} different products to the cart using Continue Shopping")
    public void addMultipleProductsToCart(int count) {
        initPages();
        productPage.FirstProduct_method();
        productPage.continueShopPopup();

        productPage.SecondProduct_method();
        productPage.continueShopPopup();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-product-id='3']"))).click();
        productPage.continueShopPopup();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-product-id='4']"))).click();
        productPage.continueShopPopup();
    }

    @Then("all {int} added products should be visible in the cart")
    public void verifyMultipleProductsCount(int expectedCount) {
        int actualCount = driver.findElements(By.xpath("//tbody/tr")).size();
        Assert.assertEquals(actualCount, expectedCount, "Cart product count mismatch!");
    }
}