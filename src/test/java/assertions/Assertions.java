package assertions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Assertions {

   WebDriver driver;
  
    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test(priority = 1)
    public void validateTitle() {
        String actualTitle = driver.getTitle();
        String expectedTitle = "Swag Labs";

        Assert.assertEquals(actualTitle, expectedTitle, "Title does not match");
    }

    @Test(priority = 2)
    public void validateURL() {
        String url = driver.getCurrentUrl();

        Assert.assertTrue(url.contains("saucedemo"), "URL does not contain expected text");
    }

    @Test(priority = 3)
    public void validateLoginFieldPresence() {
        WebElement username = driver.findElement(By.id("user-name"));

        Assert.assertNotNull(username, "Username field is null");
        Assert.assertTrue(username.isDisplayed(), "Username field is not visible");
    }

    @Test(priority = 4)
    public void validateIncorrectLogin() {
        driver.findElement(By.id("user-name")).sendKeys("wrong_user");
        driver.findElement(By.id("password")).sendKeys("wrong_pass");
        driver.findElement(By.id("login-button")).click();

        WebElement errorMsg = driver.findElement(By.cssSelector("h3[data-test='error']"));

        Assert.assertTrue(errorMsg.isDisplayed(), "Error message not displayed");
    }

    @Test(priority = 5)
    public void validateErrorMessageText() {
        String actualError = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        String expectedError = "Epic sadface: Username and password do not match any user in this service";

        Assert.assertEquals(actualError, expectedError, "Error message mismatch");
    }

    @Test(priority = 6)
    public void validateNotEqualsExample() {
        String wrongTitle = "Login Page";
        String actualTitle = driver.getTitle();

        Assert.assertNotEquals(actualTitle, wrongTitle, "Title should not match this value");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}