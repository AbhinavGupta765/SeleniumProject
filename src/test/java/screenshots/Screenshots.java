package screenshots;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshots {

    public static void main(String[] args) throws IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        TakesScreenshot ts = (TakesScreenshot) driver;
        File sourcefile = ts.getScreenshotAs(OutputType.FILE);
        File targetfile = new File(System.getProperty("user.dir") + "\\Screenshots\\SSAutomation\\ss.png");
        targetfile.getParentFile().mkdirs();
        FileHandler.copy(sourcefile, targetfile);
        
// capture screen shot from a specific section of a web page
        WebElement products = driver.findElement(By.xpath("//*[@id='main']/div/section/div/div/section[2]/h2"));
     File sourceFile = products.getScreenshotAs(OutputType.FILE);
     // Define path
     File targetFile = new File(System.getProperty("user.dir") + "\\Screenshots\\SSAutomation\\featureProduct.png");
     // Create directories if not exist
     targetFile.getParentFile().mkdirs();
     // Copy file
     FileHandler.copy(sourceFile, targetFile);
     // Quit driver
     driver.quit();
    }
}