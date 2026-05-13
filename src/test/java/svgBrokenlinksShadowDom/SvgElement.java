package svgBrokenlinksShadowDom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SvgElement {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));    
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");  
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//input[@placeholder='Username']")).click();
        driver.findElement(By.xpath("//input[@placeholder='Username']")).clear();
        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@placeholder='Password']"));
        driver.findElement(By.xpath("//input[@placeholder='Password']")).clear();
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

        String svgXpath = "//span[text()='Time']/preceding::*[name()='svg'][1]";

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement svgElement = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath(svgXpath))
            );

            System.out.println("SVG is present: " + svgElement.isDisplayed());

        } catch (Exception e) {
            System.out.println("SVG not found.");
        }
   
        driver.quit();
    }
}
