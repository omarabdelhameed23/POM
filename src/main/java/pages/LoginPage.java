package pages;

import bots.ActionsBot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginPage {
    //Variables
    private WebDriver driver; //Only one driver should be working in the entire project
    private ActionsBot actionsBot;

    //Locators
    private final By userName = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");

    //Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    //Actions
    public LoginPage login(String username, String pass) {
        driver.findElement(userName).sendKeys(username);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginButton).click();
        return this; // -> it's like return new pages.LoginPage(driver);
    }

    //Validations
    public HomePage isLoggedIn(String expectedUrl) {
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
        return new HomePage(driver);
    }
}
