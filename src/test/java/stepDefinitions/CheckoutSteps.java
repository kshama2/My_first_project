package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pom.CartPage;
import pom.ConfirmOrderPage;
import pom.PaymentPage;
import pom.ProductPage;

import static driverSetUp.DriverFactory.driver;

public class CheckoutSteps {

    private ProductPage productPage;
    private CartPage cartPage;
    private PaymentPage paymentPage;
    private ConfirmOrderPage confirmOrderPage;

    private void initPages() {
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
        paymentPage = new PaymentPage(driver);
        confirmOrderPage = new ConfirmOrderPage(driver);
    }

    @When("I add a product to the cart and open View Cart")
    public void addProductAndOpenCart() {
        initPages();
        productPage.FirstProduct_method();
        productPage.clickViewCartOnPopup();
        cartPage.verifyCartPage();
    }

    @When("I click Proceed To Checkout")
    public void clickProceedToCheckout() {
        cartPage.proceedToChekc_method();
        cartPage.verifyCheckOutPage();
    }

    @When("I click Place Order")
    public void clickPlaceOrder() {
        cartPage.placeOrderbtn_method();
        paymentPage.verifyPaymentPage();
    }

    @When("I enter card details with name {string}, card number {string}, CVC {string}, month {string}, and year {string}")
    public void enterCardDetails(String name, String cardNum, String cvc, String month, String year) {
        paymentPage.nameOnCart_Method();
        paymentPage.cardNUmberInput_Method();
        paymentPage.CVCInput_method();
        paymentPage.month_card_input_method();
        paymentPage.year_ex_method();
    }

    @When("I click Pay and Confirm Order")
    public void clickPayAndConfirmOrder() {
        paymentPage.pay_cfm_btn_method();
    }

    @Then("the {string} confirmation message should be displayed")
    public void verifyOrderPlacedConfirmation(String expectedMsg) {
        confirmOrderPage.verifyOrderConfirmation();
    }
}