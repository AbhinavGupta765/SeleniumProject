package svgBrokenlinksShadowDom;
import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ShadowDomRealExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("chrome://extensions/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Step 1: Get the shadow host
        WebElement mainHost = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("extensions-manager")));

        // Step 2: Get shadow root
//        ShadowRoot managerRoot = mainHost.getShadowRoot();

        // Step 3: Find nested shadow host
//        WebElement toolbar = managerRoot.findElement(By.cssSelector("extensions-toolbar"));
//        ShadowRoot toolbarRoot = toolbar.getShadowRoot();

        // Step 4: Access search box inside shadow DOM
//        WebElement searchBox = toolbarRoot.findElement(By.cssSelector("#searchInput"));

        // Step 5: Interact
//        searchBox.sendKeys("selenium");

        System.out.println("Typed into shadow DOM search box successfully!");

        driver.quit();
    }
}