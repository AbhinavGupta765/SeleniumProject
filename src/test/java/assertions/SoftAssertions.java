package assertions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

public class SoftAssertions {

    WebDriver driver;
    SoftAssert softAssert;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        softAssert = new SoftAssert();
    }

    @Test
    public void softAssertionTest() {

        // Step 1: Title validation (even if wrong, test continues)
        String title = driver.getTitle();
        softAssert.assertEquals(title, "Wrong Title");

        // Step 2: Executes even if above fails
        driver.findElement(By.id("user-name")).sendKeys("standard_user");

        // Step 3: Another validation
        softAssert.assertTrue(driver.findElement(By.id("login-button")).isDisplayed());

        // VERY IMPORTANT (collect results)
        softAssert.assertAll();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}