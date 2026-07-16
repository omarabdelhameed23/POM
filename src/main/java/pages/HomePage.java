package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class HomePage {
    //Variables
    private WebDriver driver;

    //Locators
    private final By addToCartbutton = By.id("add-to-cart-sauce-labs-backpack");
    private final By cartBadge = By.cssSelector(".shopping_cart_link > .shopping_cart_badge");

    //Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    //Actions
    public HomePage addToCart() {
        driver.findElement(addToCartbutton).click();
        return this;
    }

    //Validations
    public HomePage validateCartIcon(String expectedCartBadgeNumber) {
        Assert.assertEquals(driver.findElement(cartBadge).getText(), expectedCartBadgeNumber);
        return this;
    }

}
