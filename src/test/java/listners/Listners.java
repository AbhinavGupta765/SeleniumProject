package listners;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;

@Listeners(Listners.class)  // Listener attached

public class Listners implements ITestListener {

    WebDriver driver;

    // =========================
    // Test Setup & Teardown
    // =========================
    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    // =========================
    // Test Cases
    // =========================
    @Test
    public void testPass() {
        driver.get("https://www.google.com");
        String title = driver.getTitle();

        System.out.println("Title: " + title);

        Assert.assertEquals(title, "Google"); // PASS
    }

    @Test
    public void testFail() {
        driver.get("https://www.google.com");
        String title = driver.getTitle();

        System.out.println("Title: " + title);

        Assert.assertEquals(title, "Invalid Title"); // FAIL
    }

    // =========================
    // Listener Methods
    // =========================
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("STARTED: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("PASSED: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("FAILED: " + result.getName());

        // Capture Screenshot
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String path = "screenshots/" + result.getName() + ".png";

        try {
            FileUtils.copyFile(src, new File(path));
            System.out.println("Screenshot saved at: " + path);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("SKIPPED: " + result.getName());
    }
}