package C1;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prop {

    public static void main(String[] args) {

        Properties prop = new Properties();

        try {
            // ✅ Load properties file
            String path = System.getProperty("user.dir") + "/src/test/resources/config.properties";
            FileInputStream fis = new FileInputStream(path);
            prop.load(fis);

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("❌ Failed to load properties file");
            return;
        }

        // ✅ Read data
        String url = prop.getProperty("url");
        String username = prop.getProperty("username");
        String password = prop.getProperty("password");

        // ✅ Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // ✅ Open URL
        driver.get(url);

        // ✅ Perform login
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.xpath("//button[text()='Login']")).click();

        // ✅ Simple validation
        try {
            Thread.sleep(2000);
        } catch (Exception e) {}

        if (driver.getPageSource().contains("You logged into a secure area!")) {
            System.out.println("✅ Login Successful");
        } else {
            System.out.println("❌ Login Failed");
        }

        // ✅ Close browser
        driver.quit();
    }
}