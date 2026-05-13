package action;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
public class JSExecutorDifferentWays {

	public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://example.com");

        // =========================================
        // WAY 1: Direct Typecasting
        // =========================================
        ((JavascriptExecutor) driver).executeScript("alert('Way 1: Direct casting');");
        Thread.sleep(2000);
        driver.switchTo().alert().accept();

        // =========================================
        // WAY 2: Store in Variable
        // =========================================
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("console.log('Way 2: Using variable');");

        // =========================================
        // WAY 3: Return Value from JS
        // =========================================
        String title = (String) js.executeScript("return document.title;");
        System.out.println("Title: " + title);

        Long links = (Long) js.executeScript("return document.getElementsByTagName('a').length;");
        System.out.println("Total links: " + links);

        // =========================================
        // WAY 4: Pass WebElement as Argument
        // =========================================
        WebElement heading = driver.findElement(By.tagName("h1"));
        js.executeScript("arguments[0].style.border='3px solid red';", heading);

        // =========================================
        // WAY 5: Multiple Arguments
        // =========================================
        js.executeScript("arguments[0].style.backgroundColor=arguments[1];", heading, "yellow");

        // =========================================
        // WAY 6: Click Element using JS
        // =========================================
        js.executeScript("arguments[0].click();", heading);

        // =========================================
        // WAY 7: Scroll Using JS
        // =========================================
        js.executeScript("window.scrollBy(0,500);");
        js.executeScript("arguments[0].scrollIntoView(true);", heading);

        // =========================================
        // WAY 8: Set Value in Input Field
        // =========================================
        try {
            WebElement input = driver.findElement(By.tagName("input"));
            js.executeScript("arguments[0].value='Hello Selenium';", input);
        } catch (Exception e) {
            System.out.println("Input field not found");
        }

        // =========================================
        // WAY 9: Execute Async Script
        // =========================================
        js.executeAsyncScript(
                "var callback = arguments[arguments.length - 1];" +
                "setTimeout(function(){ callback('Async Done'); }, 2000);"
        );

        // =========================================
        // WAY 10: Using JS for Navigation
        // =========================================
        js.executeScript("window.location='https://www.google.com';");
        Thread.sleep(2000);

        // =========================================
        // WAY 11: Using JS to Refresh Page
        // =========================================
        js.executeScript("history.go(0);");

        // =========================================
        // WAY 12: Using JS to Highlight Element Repeatedly (Flash)
        // =========================================
        WebElement body = driver.findElement(By.tagName("body"));

        for (int i = 0; i < 3; i++) {
            js.executeScript("arguments[0].style.backgroundColor='lightblue'", body);
            Thread.sleep(300);
            js.executeScript("arguments[0].style.backgroundColor=''", body);
        }

        // =========================================
        // WAY 13: Using JS to Remove Attribute
        // =========================================
        try {
            WebElement input = driver.findElement(By.tagName("input"));
            js.executeScript("arguments[0].removeAttribute('disabled');", input);
        } catch (Exception e) {
            System.out.println("No disabled element");
        }

        // =========================================
        // WAY 14: Using JS to Fetch Inner Text
        // =========================================
        String text = (String) js.executeScript("return document.documentElement.innerText;");
        System.out.println("Page Text Length: " + text.length());

        // =========================================
        // WAY 15: Using JS Function Inside Script
        // =========================================
        js.executeScript(
                "function highlight(el){ el.style.border='5px solid green'; } highlight(arguments[0]);",
                heading
        );

        // =========================================
        // WAY 16: Using JS to Zoom Page
        // =========================================
        js.executeScript("document.body.style.zoom='80%'");
        Thread.sleep(1000);
        js.executeScript("document.body.style.zoom='100%'");

        // =========================================
        // WAY 17: Using JS to Open New Tab
        // =========================================
        js.executeScript("window.open('https://example.com','_blank');");

        // =========================================
        // WAY 18: Using JS with Conditional Logic
        // =========================================
        String result = (String) js.executeScript(
                "if(document.title.includes('Example')){ return 'Matched'; } else { return 'Not Matched'; }"
        );
        System.out.println("Condition Result: " + result);

        // =========================================
        // WAY 19: Wait Until Page Loaded using JS
        // =========================================
        for (int i = 0; i < 10; i++) {
            String state = (String) js.executeScript("return document.readyState;");
            if (state.equals("complete")) {
                System.out.println("Page Fully Loaded");
                break;
            }
            Thread.sleep(1000);
        }

        // =========================================
        // WAY 20: Using JS to Get Element Attribute
        // =========================================
        String tagName = (String) js.executeScript("return arguments[0].tagName;", heading);
        System.out.println("Tag Name: " + tagName);

        // Close browser
        Thread.sleep(3000);
        driver.quit();
    }

	}


