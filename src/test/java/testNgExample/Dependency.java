package testNgExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class Dependency {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void loginTest() {
        System.out.println("Login Test");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("inventory"));
    }

    @Test(dependsOnMethods = "loginTest")
    public void addToCartTest() {
        System.out.println("Add to Cart Test");

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(cartCount, "1");
    }

    @Test(dependsOnMethods = "addToCartTest")
    public void logoutTest() {
        System.out.println("Logout Test");

        driver.findElement(By.id("react-burger-menu-btn")).click();
        driver.findElement(By.id("logout_sidebar_link")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo"));
    }
//    Ignore Failure and Continue (alwaysRun = true)
//    @Test(dependsOnMethods = "loginTest", alwaysRun = true)
//    public void cleanupTest() {
//        System.out.println("Cleanup Test - Runs even if login fails");
//    }
//    Multiple dependency
//    @Test(dependsOnMethods = {"loginTest", "addToCartTest"})
//    public void checkoutTest() {
//        System.out.println("Checkout Test");
//    }
    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
