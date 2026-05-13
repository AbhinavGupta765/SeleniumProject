package WebTable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class webtable {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	      driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
	      WebElement table1 = driver.findElement
	         (By.xpath("/html/body/main/div/div/div[2]/form/div[2]/table"));
	      List<WebElement> r = table1.findElements(By.xpath(".//tr"));
	      for (WebElement rw : r) {
	         List<WebElement> cell = rw.findElements(By.xpath(".//td"));
	         for (WebElement c : cell) {
	            String value = c.getText();
	            System.out.println("Cells values: " + value);
	         }
	      }

	      driver.quit();
	   }
	}




