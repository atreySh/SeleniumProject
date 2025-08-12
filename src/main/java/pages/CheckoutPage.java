package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.messages.types.Duration;

public class CheckoutPage {

    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCheckoutButton() {
    	
        driver.findElement(By.id("checkout")).click();
    }

    public void enterFirstName(String firstName) {
        driver.findElement(By.id("first-name")).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        driver.findElement(By.id("last-name")).sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {
        driver.findElement(By.id("postal-code")).sendKeys(postalCode);
    }

    public void clickContinueButton() {
        driver.findElement(By.id("continue")).click();
    }

    public void clickFinishButton() {
        driver.findElement(By.id("finish")).click();
    }

    public boolean isConfirmationDisplayed() {
        return driver.findElements(By.xpath("//h2[text()='Thank you for your order!']")).size() > 0;
    }
}
