package testNgExample;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
//no need to be dependent on looping statement for multiple data for a TC
public class ParameterizationDataProvider {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/login");
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {

        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys(username);

        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(password);

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Validation
        String message = driver.findElement(By.id("flash")).getText();

        if (username.equals("tomsmith") && password.equals("SuperSecretPassword!")) {
            Assert.assertTrue(message.contains("You logged into a secure area!"));
        } else {
            Assert.assertTrue(message.contains("Your username is invalid!") 
                           || message.contains("Your password is invalid!"));
        }
    }
//    @Test(dataProvider = "loginData", indices = {0, 2})
//    above we can use when if we want to run the TC with specific Test Data
//    in this case its 0,2
  
    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][]{
                {"tomsmith", "SuperSecretPassword!"},   // valid
                {"wrongUser", "SuperSecretPassword!"},  // invalid user
                {"tomsmith", "wrongPass"},              // invalid pass
                {"invalid", "invalid"}                  // both wrong
        };
    }
   

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}