package action;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class JavaScriptExecutorFullDemo {

	public static void main(String[] args) throws InterruptedException {
		  // Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://example.com");

        // Typecasting driver to JavascriptExecutor
        JavascriptExecutor js = (JavascriptExecutor)driver;

        // 1. Alert
        js.executeScript("alert('Hello from JavaScriptExecutor');");
        Thread.sleep(2000);
        driver.switchTo().alert().accept();

        // 2. Get Title
        String title = (String) js.executeScript("return document.title;");
        System.out.println("Title: " + title);

        // 3. Get URL & Domain
        String url = (String) js.executeScript("return document.URL;");
        String domain = (String) js.executeScript("return document.domain;");
        System.out.println("URL: " + url);
        System.out.println("Domain: " + domain);

        // 4. Scroll Down
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(1000);

        // 5. Scroll Up
        js.executeScript("window.scrollTo(0, 0);");

        // 6. Scroll by Pixel
        js.executeScript("window.scrollBy(0, 500);");

        // 7. Zoom In & Out
        js.executeScript("document.body.style.zoom='50%'");
        Thread.sleep(1000);
        js.executeScript("document.body.style.zoom='100%'");

        // 8. Refresh Page
        js.executeScript("history.go(0);");
        Thread.sleep(2000);

        // Example element (may not exist on example.com, adjust as needed)
        // Replace with real locator for real testing
        WebElement element = driver.findElement(By.tagName("h1"));

        // 9. Highlight Element
        js.executeScript("arguments[0].style.border='3px solid red'", element);

        // 10. Scroll to Element
        js.executeScript("arguments[0].scrollIntoView(true);", element);

        // 11. Click using JS
        js.executeScript("arguments[0].click();", element);

        // 12. Get Inner Text
        String innerText = (String) js.executeScript("return document.documentElement.innerText;");
        System.out.println("Page Text: " + innerText);

        // 13. Flash Element
        for (int i = 0; i < 5; i++) {
            js.executeScript("arguments[0].style.backgroundColor='yellow'", element);
            Thread.sleep(200);
            js.executeScript("arguments[0].style.backgroundColor=''", element);
        }

        // 14. Open New Tab
        js.executeScript("window.open('https://google.com','_blank');");

        // 15. Navigate using JS
        js.executeScript("window.location='https://example.com';");

        // 16. Count Links
        Long links = (Long) js.executeScript("return document.getElementsByTagName('a').length;");
        System.out.println("Total Links: " + links);

        // 17. Wait for Page Load
        for (int i = 0; i < 10; i++) {
            String state = (String) js.executeScript("return document.readyState;");
            if (state.equals("complete")) {
                System.out.println("Page loaded completely");
                break;
            }
            Thread.sleep(1000);
        }

        // 18. Async Script Example
        js.executeAsyncScript(
                "var callback = arguments[arguments.length - 1];" +
                "window.setTimeout(function(){ callback('Done'); }, 2000);"
        );

        // 19. Set Value in Input (if exists)
        try {
            WebElement input = driver.findElement(By.tagName("input"));
            js.executeScript("arguments[0].value='Test User';", input);
        } catch (Exception e) {
            System.out.println("No input field found");
        }

        // 20. Remove Disabled Attribute (if exists)
        try {
            WebElement disabled = driver.findElement(By.tagName("input"));
            js.executeScript("arguments[0].removeAttribute('disabled');", disabled);
        } catch (Exception e) {
            System.out.println("No disabled element found");
        }

        // 21. Get Value of Input (if exists)
        try {
            WebElement input = driver.findElement(By.tagName("input"));
            String value = (String) js.executeScript("return arguments[0].value;", input);
            System.out.println("Input Value: " + value);
        } catch (Exception e) {
            System.out.println("Cannot fetch value");
        }

        // Close browser
        Thread.sleep(3000);
        driver.quit();
    }
	}


