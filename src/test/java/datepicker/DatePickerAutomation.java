package datepicker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class DatePickerAutomation {

	public static void main(String[] args) throws InterruptedException {
	    WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.findElement(By.xpath("//*[@id='txtDate']")).click();
        WebElement monthDropdown = driver.findElement(By.className("ui-datepicker-month"));
        Select monthSelect = new Select(monthDropdown);
        monthSelect.selectByVisibleText("Dec");
        WebElement yearDropdown = driver.findElement(By.className("ui-datepicker-year"));
        Select yearSelect = new Select(yearDropdown);
        yearSelect.selectByVisibleText("2021");
        String targetDate = "15";

        for (WebElement date : driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//a"))) {
            if (date.getText().equals(targetDate)) {
                date.click();
                break;
            }
        }
        Thread.sleep(3000);

        driver.quit();
	}

}
