package dropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdown {

	public static void main(String[] args) throws InterruptedException {
		  WebDriver driver = new ChromeDriver();
		    driver.manage().window().maximize();
		    driver.navigate().to("https://the-internet.herokuapp.com/");
		    driver.findElement(By.xpath("//a[normalize-space()='Dropdown']")).click();
          WebElement dd = driver.findElement(By.xpath("//select[@id='dropdown']"));
	      Select ddr = new Select(dd);
//	      ddr.selectByVisibleText("Option 1");
//	      ddr.selectByValue("2");
//	      ddr.selectByIndex(2);
	    List<WebElement> options = ddr.getOptions();
	    System.out.println("Options: " + options.size());
	    for(int i=0;i<options.size(); i++) {
	    	 System.out.println(options.get(i).getText());	    }
	      Thread.sleep(2000);
	      driver.quit();
	      }

}
