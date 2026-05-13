package cromeOptions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ToggleExecution {
    public static void main(String[] args) {

//        ChromeOptions options = new ChromeOptions();
//        options.addArguments("--headless=new"); 
//        options.addArguments("--disable-gpu");
//        options.addArguments("--window-size=1920,1080");
//
//        WebDriver driver = new ChromeDriver(options);
//
//        driver.get("https://www.google.com");
//        System.out.println("Title: " + driver.getTitle());
//
//        driver.quit();
        boolean isHeadless = Boolean.parseBoolean(System.getProperty("headless", "true"));

        ChromeOptions options = new ChromeOptions();

        if (isHeadless) {
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");
        }

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.google.com");
        System.out.println("Title: " + driver.getTitle());

        driver.quit();
    }
}