package ActionsClassDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class sliderKeyboardWindowExample {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://jqueryui.com/slider/");

        // ✅ Switch to iframe
        driver.switchTo().frame(driver.findElement(By.cssSelector("iframe.demo-frame")));

        WebElement slider = driver.findElement(By.cssSelector(".ui-slider-handle"));
        slider.click();
        Thread.sleep(1000);

        // ✅ Move slider RIGHT
        for (int i = 0; i < 20; i++) {
            slider.sendKeys(Keys.ARROW_RIGHT);
        }
        Thread.sleep(4000);
        // ✅ Move slider LEFT
        for (int i = 0; i < 10; i++) {
            slider.sendKeys(Keys.ARROW_LEFT);
        }


        // ✅ Better keyboard actions
        slider.sendKeys(Keys.HOME); // min
        Thread.sleep(500);
        slider.sendKeys(Keys.END);  // max

        // Exit iframe
        driver.switchTo().defaultContent();

        // ✅ Proper way to open new tab (IMPORTANT)
        driver.switchTo().newWindow(WindowType.TAB);

        driver.get("https://www.google.com");

        // ✅ Window handling
        Set<String> handles = driver.getWindowHandles();
        List<String> tabs = new ArrayList<>(handles);

        driver.switchTo().window(tabs.get(0));
        System.out.println("Back to first tab");

        Thread.sleep(1000);

        driver.switchTo().window(tabs.get(1));
        System.out.println("Switched to second tab");

        Thread.sleep(2000);

        driver.quit();
    }
}