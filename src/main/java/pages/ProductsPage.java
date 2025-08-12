package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductsPage {
    private WebDriver driver;

    // Locators
    private By title = By.cssSelector(".title");
    private By productList = By.className("inventory_item");
    private By addToCartButton = By.xpath("//button[contains(text(),'Add to cart')]");
    private By cartIcon = By.className("shopping_cart_link");
    private By productName = By.className("inventory_item_name");
    private By sortDropdown = By.className("product_sort_container");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page Actions
    public boolean isOnProductsPage() {
        return driver.findElement(title).getText().equals("Products");
    }

    public int getProductCount() {
        List<WebElement> items = driver.findElements(productList);
        return items.size();
    }

    public void addFirstProductToCart() {
        driver.findElements(addToCartButton).get(0).click();
    }

    public void clickCartIcon() {
        driver.findElement(cartIcon).click();
    }

    public String getFirstProductName() {
        return driver.findElements(productName).get(0).getText();
    }
    public void clickAddToCart(String productName) {
        // Example: productName = "Sauce Labs Backpack"
        String xpath = "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button";
        driver.findElement(By.xpath(xpath)).click();
    }

  

    public void sortByOption(String optionText) {
        WebElement dropdown = driver.findElement(sortDropdown);
        dropdown.click();
        dropdown.findElement(By.xpath("//option[contains(text(),'" + optionText + "')]")).click();
    }

	public Object goToCart() {
		// TODO Auto-generated method stub
		return null;
	}
}
