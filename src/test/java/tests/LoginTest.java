package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest {
    //Variables
    WebDriver driver;

    //Tests
    @Test
    public void validLoginTC() {
        new LoginPage(driver)
                .login("standard_user", "secret_sauce")
                .isLoggedIn("https://www.saucedemo.com/inventory.html");
    }
    @Test
    public void invalidLoginTC() {
        new LoginPage(driver)
                .login("omar", "secret_sauce")
                .isLoggedIn("https://www.saucedemo.com/inventory.html");
    }


    //Configurations
    @BeforeMethod
    public void setup() {
        EdgeOptions edgeOptions = new EdgeOptions();
        edgeOptions.addArguments("--start-maximized");
        driver = new EdgeDriver(edgeOptions);
        driver.navigate().to("https://www.saucedemo.com/");
    }
    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
