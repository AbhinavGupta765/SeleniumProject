package cromeOptions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class RemoveAutomationBanner {
    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();

        // Disable automation info bar while execution of the script
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});

        options.setExperimentalOption("useAutomationExtension", false);

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.google.com");

        driver.quit();
    }
}