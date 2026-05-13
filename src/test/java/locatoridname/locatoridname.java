package locatoridname;
import java.time.Duration;
import java.util.Set;
import java.util.function.Function;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class locatoridname {

	public static void main(String[] args) throws InterruptedException {
		  WebDriver driver = new ChromeDriver();
		    driver.manage().window().maximize();
//		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		    driver.get("https://the-internet.herokuapp.com/");
		    driver.navigate().to("https://the-internet.herokuapp.com/");
//		    in navignate we can pass the url as an object and string both but in get only as string
//		    Scenario1: Locator matching with single web element
//		    findElement - single web element return type -> WebElement
//		    findElements - single web element return type -> List<WebElement>
//		    Scenario2: Locator matching with multi web elements
//		    findElement - single web element return type -> WebElement
//		    findElements - multiple web elements return type -> List<WebElement>
//		    Scenario3: Locator is not matching with any web element/s
//		    findElement - No Such Elements Exception
//		    findElements - will not throw any exception. Returns 0
//		    List<WebElement> link =driver.findElements(By.xpath("//*[@id=\"content\"]/ul/li"));
//		    List<WebElement> links = driver.findElements(By.tagName("a"));
//		    System.out.println("Total Links: " + links.size());
//		    for (WebElement link : links) {
//		        System.out.println("Text: " + link.getText());
//		        System.out.println("URL : " + link.getAttribute("href"));  
//		    }
		    driver.getCurrentUrl();
		    driver.getPageSource();
//		   String a = driver.getWindowHandle();

// ✅ Navigate to correct page where "Click Here" exists
		    driver.findElement(By.linkText("Multiple Windows")).click();

// Explicit wait Advantages ->1:Finding element is inclusive,Conditional based,it will wait for the condition to be true then it will consider time, we
//		    need to write multiple statements for multiple elements
//		    WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(2));
//		    WebElement url = mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='content']/ul/li[33]/a")));
//		    url.click();
//		    Fluent wait
		    Wait<WebDriver> mywait =new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(30)).
		    		pollingEvery(Duration.ofSeconds(5)).ignoring(NoSuchElementException.class);
		    WebElement element = mywait.until(new Function<WebDriver, WebElement>() {
		        public WebElement apply(WebDriver driver) {
		            return driver.findElement(By.linkText("Click Here"));
		        }});

//		    driver.findElement(By.linkText("Click Here")).click();
		    element.click();
		    Thread.sleep(2000);

// ✅ Handle multiple windows
		    Set<String> a = driver.getWindowHandles();
		    System.out.println(a);

// Optional: Switch to new window
		    for (String window : a) {
		        driver.switchTo().window(window);
		    }

		    System.out.println("Current Page Title: " + driver.getTitle());

		    driver.close();         
		    
            }
}