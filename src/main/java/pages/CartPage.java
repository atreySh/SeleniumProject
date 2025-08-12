package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private WebDriver driver;

    // Locators
    private By cartTitle = By.cssSelector(".title");
    private By cartItemName = By.className("inventory_item_name");
    private By checkoutButton = By.id("checkout");
    private By removeButton = By.xpath("//button[text()='Remove']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page Actions
    public boolean isOnCartPage() {
        return driver.findElement(cartTitle).getText().equalsIgnoreCase("Your Cart");
    }

    public String getCartItemName() {
        return driver.findElement(cartItemName).getText();
    }
    public  boolean isProductInCart(String productName) {
        // This checks if the product appears in the cart list
        String xpath = "//div[@class='cart_item']//div[@class='inventory_item_name' and text()='" + productName + "']";
        return driver.findElements(By.xpath(xpath)).size() > 0;
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }

    public void removeItemFromCart() {
        driver.findElement(removeButton).click();
    }
}
