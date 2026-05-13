package listners;

import org.openqa.selenium.*;
import org.testng.ITestListener;
import org.testng.ITestResult;
import java.io.File;
import org.apache.commons.io.FileUtils;

public class MyListener implements ITestListener {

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

        // 🔥 CRITICAL FIX
        Object testClass = result.getInstance();
        WebDriver driver = ((BaseTest) testClass).getDriver();

        if (driver != null) {

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            new File("screenshots").mkdirs();

            String path = "screenshots/" + result.getName() + ".png";

            try {
                FileUtils.copyFile(src, new File(path));
                System.out.println("Screenshot saved: " + path);
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            System.out.println("Driver is NULL in Listener");
        }
    }
}