package listners;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
//why not to use this concept current thing because if we have 100 test class
//so in all the class i have to all listner in all the 100 class
//@Listeners(MyListener.class)
public class BaseTest {

    public static WebDriver driver;

    public WebDriver getDriver() {
        return driver;
    }

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void verifyGoogleTitle() {
        driver.get("https://www.google.com");
        Assert.assertEquals(driver.getTitle(), "Google");
    }

    @Test
    public void verifyGoogleURL() {
        driver.get("https://www.google.com");
        Assert.assertTrue(driver.getCurrentUrl().contains("google"));
    }

    @Test
    public void verifyFailureCase() {
        driver.get("https://www.google.com");
        Assert.assertEquals(driver.getTitle(), "Wrong Title");
    }
//    Other way to implement listners but for this we need to add listners in Xml file
//    1. REMOVE from BaseTest:
//    	@Listeners(MyListener.class)
//    	2. ADD to testng.xml:
//    	<listeners>
//    	    <listener class-name="listeners.MyListener"/>
//    	</listeners>
}