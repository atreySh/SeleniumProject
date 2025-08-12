package stepdefinitions;

import base.DriverFactory;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.LoginPage;

public class LoginSteps {

    WebDriver driver;
    LoginPage loginPage;

    @Given("User is on SauceDemo login page")
    public void user_is_on_saucedemo_login_page() throws InterruptedException {
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(driver);
        Thread.sleep(1000);
    }

    @When("User enters username {string} and password {string}")
    public void user_enters_username_and_password(String username, String password) throws InterruptedException {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        Thread.sleep(1000);
    }

    @And("Clicks on login button")
    public void clicks_on_login_button() throws InterruptedException {
    	Thread.sleep(1000);
        loginPage.clickLogin();
    }

    @Then("User should be redirected to the products page")
    public void user_should_be_redirected_to_the_products_page() throws InterruptedException {
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, "Swag Labs", "User not redirected to Products page!");
        Thread.sleep(1000);
    }

    @Then("User should see an error message")
    public void user_should_see_an_error_message() throws InterruptedException {
        String error = loginPage.getErrorMessage();
        Thread.sleep(1000);
        Assert.assertTrue(error != null && !error.isEmpty(), "Error message not displayed");
    }
}
