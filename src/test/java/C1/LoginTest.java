package C1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import excel.ExcelUtils;

public class LoginTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://practice.expandtesting.com/login");

        String path = "C:\\Users\\gsuni\\eclipse-workspace\\SeleniumProject\\src\\test\\java\\testData\\LoginData.xlsx";

        ExcelUtils excel = new ExcelUtils(path, "Login");

        int rows = excel.getRowCount();
        System.out.println("Total rows: " + rows);

        for (int i = 1; i < rows; i++) {

            String username = excel.getCellDataByColumnName(i, "Username");
            String password = excel.getCellDataByColumnName(i, "Password");
            String expected = excel.getCellDataByColumnName(i, "ExpectedResult");

            // Enter username
            driver.findElement(By.id("username")).clear();
            driver.findElement(By.id("username")).sendKeys(username);

            // Enter password
            driver.findElement(By.id("password")).clear();
            driver.findElement(By.id("password")).sendKeys(password);

            // Click login
            driver.findElement(By.xpath("//button[text()='Login']")).click();

            // Wait
            try {
                Thread.sleep(2000);
            } catch (Exception e) {
                e.printStackTrace();
            }

            // ✅ VALIDATION
            if (expected.equalsIgnoreCase("Valid")) {

                boolean isLoggedIn = driver.getPageSource().contains("You logged into a secure area!");

                if (isLoggedIn) {
                    System.out.println("✅ Valid login PASSED for: " + username);
                } else {
                    System.out.println("❌ Valid login FAILED for: " + username);
                }

                // Logout to continue next iteration
                driver.findElement(By.xpath("//a[text()='Logout']")).click();

            } else {

                boolean isErrorDisplayed = driver.getPageSource().contains("Your username is invalid!");

                if (isErrorDisplayed) {
                    System.out.println("✅ Invalid login PASSED for: " + username);
                } else {
                    System.out.println("❌ Invalid login FAILED for: " + username);
                }
            }
        }

        excel.close();
        driver.quit();
    }
}