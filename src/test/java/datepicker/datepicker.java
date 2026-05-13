package datepicker;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class datepicker {
//    selecting future date
    static void selectMonthYear(WebDriver driver, String m, String y) {
        while (true) {
            String cm = driver.findElement(By.cssSelector(".ui-datepicker-month")).getText();
            String cy = driver.findElement(By.cssSelector(".ui-datepicker-year")).getText();
            if (cm.equals(m) && cy.equals(y)) {
                break;
            }
            driver.findElement(By.cssSelector(".ui-datepicker-next")).click(); // Next button
        }
    }

    static void selectDate(WebDriver driver, String d) {
        List<WebElement> alldates = driver.findElements(
                By.xpath("//table[@class='ui-datepicker-calendar']//a"));
        for (WebElement dt : alldates) {
            if (dt.getText().equals(d)) {
                dt.click();
                break;
            }
        }
    }
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://jqueryui.com/datepicker/");
        driver.switchTo().frame(0);
        String y = "2026";
        String m = "May";
        String d = "21";
        driver.findElement(By.id("datepicker")).click();
        selectMonthYear(driver, m, y);
        selectDate(driver, d);
    
    }
}