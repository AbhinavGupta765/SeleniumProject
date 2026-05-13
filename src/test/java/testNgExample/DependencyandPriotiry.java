package testNgExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class DependencyandPriotiry {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test(priority = 1)
    public void openApplication() {
        System.out.println("Open Application");
        Assert.assertTrue(driver.getTitle().contains("Swag Labs"));
    }

    @Test(priority = 2, dependsOnMethods = "openApplication")
    public void loginTest() {
        System.out.println("Login Test");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Test(priority = 3, dependsOnMethods = "loginTest")
    public void addToCartTest() {
        System.out.println("Add To Cart Test");

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();

        Assert.assertEquals(cartCount, "1");
    }

    @Test(priority = 4, dependsOnMethods = "addToCartTest")
    public void logoutTest() {
        System.out.println("Logout Test");

        driver.findElement(By.id("react-burger-menu-btn")).click();
        driver.findElement(By.id("logout_sidebar_link")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo"));
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}