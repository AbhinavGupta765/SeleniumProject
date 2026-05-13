package C1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class F1 {

	public static void main(String[] args) {
//	    ChromeOptions options = new ChromeOptions();
//	    options.addArguments("--start-maximized"); 
	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.get("https://the-internet.herokuapp.com/");
	    System.out.println("Page Title: " + driver.getTitle());
	    String a = driver.getTitle();
	    if (a.equalsIgnoreCase("The Internet")) {
	        System.out.println("Title Matched");
	    } else {
	        System.out.println("Title Not Matched");
	    }
	    driver.quit();
	}}