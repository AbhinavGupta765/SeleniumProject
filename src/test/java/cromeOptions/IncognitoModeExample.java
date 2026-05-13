package cromeOptions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class IncognitoModeExample {
    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();

        // Enable Incognito mode while execution
        options.addArguments("--incognito");

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.google.com");
        System.out.println("Title: " + driver.getTitle());

        driver.quit();
    }
}