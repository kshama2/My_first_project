package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pom.HomePage;
import pom.ProductPage;
import pom.ViewProductPage;

import static driverSetUp.DriverFactory.driver;


public class ProductSteps {

    private HomePage homePage;
    private ProductPage productPage;
    private ViewProductPage viewProductPage;
    private String copiedProductName;

    private void initPages() {
        homePage = new HomePage(driver);
        productPage = new ProductPage(driver);
        viewProductPage = new ViewProductPage(driver);
    }

    @When("I expand the {string} category on the left sidebar")
    public void expandCategory(String category) {
        initPages();
        homePage.categorylink();
    }

    @When("I click on the {string} sub-category")
    public void clickSubCategory(String subCategory) {
        homePage.TshirtFilterMethod();
    }

    @Then("the category URL and heading should match {string}")
    public void verifyCategoryHeading(String expectedHeading) {
        productPage.verifyHeading(expectedHeading);
    }

    @When("I navigate to the Products page")
    public void navigateToProductsPage() {
        initPages();
        homePage.ProductPageMethod();
        productPage.verifyProductsPage();
    }

    @When("I copy the first product name and enter it into the search bar")
    public void copyAndEnterProductName() {
        copiedProductName = productPage.productName_M();
        productPage.searchProductMethod(copiedProductName);
    }

    @When("I click the Search button")
    public void clickSearchButton() {
        productPage.searchBtnMethod();
    }

    @Then("only the searched product should be visible under {string}")
    public void verifySearchedProductHeading(String expectedHeading) {
        productPage.verifyHeading(expectedHeading);
    }

    @When("I click View Product on the first product")
    public void clickViewProduct() {
        productPage.ViewProduct_method();
        viewProductPage.verifyViewProductPage();
    }

    @When("I scroll down to the Write Your Review section")
    public void scrollToReviewSection() {
        // Scroll is handled inside viewProductPage.nameOFuserInput()
    }

    @When("I enter reviewer name {string}, email {string}, and review text {string}")
    public void enterReviewDetails(String name, String email, String review) {
        viewProductPage.nameOFuserInput(name);
        viewProductPage.emailOfuser(email);
        viewProductPage.reviewtextInput(review);
    }

    @When("I click the Submit review button")
    public void clickSubmitReview() {
        viewProductPage.reviewSubmitbtn();
    }

    @Then("the {string} confirmation message should appear")
    public void verifyReviewConfirmation(String expectedMsg) {
        viewProductPage.verifyReviewSuccess();
    }
}