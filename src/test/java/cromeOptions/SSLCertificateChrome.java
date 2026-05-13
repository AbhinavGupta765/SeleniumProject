package cromeOptions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SSLCertificateChrome {
    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();

        // Ignore SSL certificate errors
        options.setAcceptInsecureCerts(true);
        options.addArguments("--ignore-certificate-errors");

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://expired.badssl.com/");
        System.out.println("Title: " + driver.getTitle());

        driver.quit();
    }
}