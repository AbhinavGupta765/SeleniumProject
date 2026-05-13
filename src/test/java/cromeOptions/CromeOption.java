package cromeOptions;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

public class CromeOption {

    public static void main(String[] args) {

        // 🔹 1. Create ChromeOptions object
        ChromeOptions options = new ChromeOptions();

        // 🔹 2. Add arguments BEFORE driver launch
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-gpu");
        options.addArguments("--ignore-certificate-errors");

        // 🔹 3. User-Agent
        options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64)");

        // 🔹 4. Download Preferences
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", "C:\\Downloads");
        prefs.put("download.prompt_for_download", false);
        prefs.put("profile.default_content_settings.popups", 0);
        prefs.put("profile.managed_default_content_settings.images", 2);

        options.setExperimentalOption("prefs", prefs);

        // 🔹 5. Accept insecure certs
        options.setAcceptInsecureCerts(true);

        // 🔹 6. Logging
        LoggingPreferences logPrefs = new LoggingPreferences();
        logPrefs.enable(LogType.PERFORMANCE, Level.ALL);
        options.setCapability("goog:loggingPrefs", logPrefs);

        // 🔹 7. Launch browser (ONLY ONCE)
        WebDriver driver = new ChromeDriver(options);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            // 🔹 8. Open website
            driver.get("https://www.google.com");

            // 🔹 9. Print title
            System.out.println("Page Title: " + driver.getTitle());

            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 🔹 10. Close browser
            driver.quit();
        }
    }
}