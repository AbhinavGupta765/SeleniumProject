package testNgExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTestNg {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test(priority = 1)
    public void verifyLoginPageTitle() {
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
        Assert.assertTrue(title.contains("Swag Labs"));
    }

    @Test(priority = 2)
    public void enterUsername() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
    }

    @Test(priority = 3)
    public void enterPassword() {
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
    }

    @Test(priority = 4)
    public void clickLoginButton() {
        driver.findElement(By.id("login-button")).click();
    }

    @Test(priority = 5)
    public void verifyLoginSuccess() {
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);
        Assert.assertTrue(currentUrl.contains("inventory"));
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}