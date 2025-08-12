package stepdefinitions;

import base.DriverFactory;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CheckoutSteps {

    @Given("user logs into the application with username {string} and password {string}")
    public void user_logs_into_application(String username, String password) throws InterruptedException {
        DriverFactory.initDriver();
        WebDriver driver = DriverFactory.getDriver();

        driver.get("https://www.saucedemo.com/");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
        Thread.sleep(2000);
    }

    @When("user adds the product {string} to their shopping cart")
    public void user_adds_product_to_cart(String productName) throws InterruptedException {
        WebDriver driver = DriverFactory.getDriver();
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.clickAddToCart(productName);
        Thread.sleep(2000);
    }

    @When("user navigates to the shopping cart page")
    public void user_navigates_to_shopping_cart() throws InterruptedException {
        WebDriver driver = DriverFactory.getDriver();
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.clickCartIcon();
        Thread.sleep(2000);
    }

    @Then("the product {string} should be visible in the cart")
    public void product_should_be_visible_in_cart(String productName) throws InterruptedException {
        WebDriver driver = DriverFactory.getDriver();
        CartPage cartPage = new CartPage(driver);
        boolean isPresent = cartPage.isProductInCart(productName);
        Assert.assertTrue(isPresent, "Product '" + productName + "' is not visible in the cart.");
        Thread.sleep(2000);
    }

    @When("user proceeds to checkout")
    public void user_proceeds_to_checkout() throws InterruptedException {
        WebDriver driver = DriverFactory.getDriver();
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();
        Thread.sleep(2000);
    }

    @When("user enters checkout information: first name {string}, last name {string}, and postal code {string}")
    public void user_enters_checkout_information(String firstName, String lastName, String postalCode) throws InterruptedException {
        WebDriver driver = DriverFactory.getDriver();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterFirstName(firstName);
        checkoutPage.enterLastName(lastName);
        checkoutPage.enterPostalCode(postalCode);
        checkoutPage.clickContinueButton();
        Thread.sleep(2000);
    }

    @When("user completes the purchase")
    public void user_completes_purchase() throws InterruptedException {
        WebDriver driver = DriverFactory.getDriver();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.clickFinishButton();
        Thread.sleep(2000);
    }

    @Then("a confirmation message should appear indicating successful order placement")
    public void confirmation_message_should_appear() throws InterruptedException {
        WebDriver driver = DriverFactory.getDriver();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        boolean isDisplayed = checkoutPage.isConfirmationDisplayed();
        Assert.assertTrue(isDisplayed, "Confirmation message was not displayed.");
        Thread.sleep(2000);
    }
}
