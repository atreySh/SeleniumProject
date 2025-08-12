package stepdefinitions;

import org.openqa.selenium.WebDriver;

import base.BaseTest;
import base.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class cartSteps extends BaseTest {

    LoginPage loginPage;
    ProductsPage productsPage;
    WebDriver driver;
    CartPage  cartPage ;
    @Given("user logs in with username {string} and password {string}")
    public void user_logs_in(String username, String password) throws InterruptedException {
    	   DriverFactory.initDriver();
           driver = DriverFactory.getDriver();

           // Navigate to site
           driver.get("https://www.saucedemo.com/");
           Thread.sleep(1000);

           // Login
           loginPage = new LoginPage(driver);
           loginPage.enterUsername("standard_user");
           loginPage.enterPassword("secret_sauce");
           loginPage.clickLogin();
           Thread.sleep(1000);
       	productsPage = new ProductsPage(driver);
    }

    @When("user adds {string} to cart")
    public void user_adds_to_cart(String productName) throws InterruptedException {
    
        productsPage.clickAddToCart(productName);
        Thread.sleep(1000);
        
    }

    @When("user opens the cart")
    public void user_opens_the_cart() throws InterruptedException {
    	productsPage.clickCartIcon();
        Thread.sleep(1000);
    }

    @Then("{string} should be visible in the cart")
    public void product_should_be_in_cart(String expectedProductName) throws InterruptedException {
    	cartPage = new CartPage(driver);
    	boolean result = cartPage.isProductInCart(expectedProductName);
        
        
        assert result;
        Thread.sleep(1000);
    }
}
