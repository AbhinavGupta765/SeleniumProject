package parallelExecution;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ParallelTesting {

    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public WebDriver getDriver() {
        return tlDriver.get();
    }

    @BeforeMethod
    @Parameters("browser")
    public void setup(String br) {

        System.out.println("Browser: " + br);
        System.out.println("Thread ID: " + Thread.currentThread().getId());

        WebDriver driver = null;

        switch (br.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            default:
                throw new RuntimeException("Invalid browser");
        }

        tlDriver.set(driver);

        getDriver().manage().window().maximize();
        getDriver().get("https://the-internet.herokuapp.com/login");
    }

    @Test
    public void validLogin() {
        getDriver().findElement(By.id("username")).sendKeys("tomsmith");
        getDriver().findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        getDriver().findElement(By.cssSelector("button[type='submit']")).click();

        String msg = getDriver().findElement(By.id("flash")).getText();
        Assert.assertTrue(msg.contains("secure area"));
    }

    @Test
    public void invalidLogin() {
        getDriver().findElement(By.id("username")).sendKeys("wrongUser");
        getDriver().findElement(By.id("password")).sendKeys("wrongPass");
        getDriver().findElement(By.cssSelector("button[type='submit']")).click();

        String msg = getDriver().findElement(By.id("flash")).getText();
        Assert.assertTrue(msg.contains("invalid"));
    }

    @AfterMethod
    public void tearDown() {
        getDriver().quit();
        tlDriver.remove();
    }
}