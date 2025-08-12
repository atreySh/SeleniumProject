package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;

    // Locators
    private By pageTitle = By.className("title"); // e.g., "Products"
    private By menuButton = By.id("react-burger-menu-btn");
    private By logoutLink = By.id("logout_sidebar_link");

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public boolean isPageLoaded() {
        return driver.findElement(pageTitle).isDisplayed();
    }

    public void clickMenu() {
        driver.findElement(menuButton).click();
    }

    public void clickLogout() {
        clickMenu();
        driver.findElement(logoutLink).click();
    }
}
