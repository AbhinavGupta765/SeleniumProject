package testNgExample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class AllTestNgAnnotation {

    WebDriver driver;

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Before Suite - Setup system properties");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("After Suite - Generate reports");
    }
  
    @BeforeTest
    public void beforeTest() {
        System.out.println("Before Test - Open DB connection / preconditions");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("After Test - Close DB connection");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("Before Class - Launch Browser");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterClass
    public void afterClass() {
        System.out.println("After Class - Close Browser");
        driver.quit();
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Before Method - Navigate to URL");
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("After Method - Clear cookies");
        driver.manage().deleteAllCookies();
    }

    @Test(priority = 1)
    public void test1() {
        System.out.println("Test 1 - Verify Title");
        String title = driver.getTitle();
        System.out.println("Title: " + title);
    }

    @Test(priority = 2)
    public void test2() {
        System.out.println("Test 2 - Verify URL");
        String url = driver.getCurrentUrl();
        System.out.println("URL: " + url);
        
//        Before Suite
//        Before Test
//        Before Class
//        Before Method
//        Test 1
//        After Method
//        Before Method
//        Test 2
//        After Method
//        After Class
//        After Test
//        After Suite
    }
}