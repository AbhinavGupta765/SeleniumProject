package ActionsClassDemo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.Keys;
import java.time.Duration;
public class action {

	public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demoqa.com/buttons");
//        build - create action
//        perform - complete action
//        getText will only get inner text only if its not there it will return null or blank so we will use 
//        getAttribute method to get the text of the attribute
//        Actions- class, will be used to perform mouse actions
//        Action - interface, will be used to store created actions
        Actions actions = new Actions(driver);
        WebElement doubleClickBtn = driver.findElement(By.id("doubleClickBtn"));
        actions.doubleClick(doubleClickBtn).perform();
        Thread.sleep(4000);
      WebElement rightClickBtn = driver.findElement(By.id("rightClickBtn"));
        actions.contextClick(rightClickBtn).perform();
        Thread.sleep(4000);
        // Click and Hold

        WebElement clickMeBtn = driver.findElement(By.xpath("//button[text()='Click Me']"));
        actions.clickAndHold(clickMeBtn).pause(Duration.ofSeconds(2)).release().perform();
        Thread.sleep(4000);
        //  Mouse Hover

        driver.navigate().to("https://demoqa.com/menu");
        WebElement mainItem = driver.findElement(By.xpath("//a[text()='Main Item 2']"));
        actions.moveToElement(mainItem).perform();
        Thread.sleep(4000);
        // 5. Drag and Drop

        driver.navigate().to("https://demoqa.com/droppable");
        WebElement source = driver.findElement(By.id("draggable"));
        WebElement target = driver.findElement(By.id("droppable"));
        actions.dragAndDrop(source, target).perform();
        Thread.sleep(4000);
        // 6. Drag and Drop by Offset

        actions.dragAndDropBy(source, 100, 50).perform();
        Thread.sleep(4000);
        // 7. Keyboard Actions

        driver.navigate().to("https://demoqa.com/text-box");

        WebElement fullName = driver.findElement(By.id("userName"));
        WebElement email = driver.findElement(By.id("userEmail"));
        fullName.sendKeys("John Doe");
        Thread.sleep(4000);
        // CTRL + A, CTRL + C, TAB, CTRL + V
        actions.keyDown(Keys.CONTROL)
                .sendKeys("a")
                .sendKeys("c")
                .keyUp(Keys.CONTROL)
                .sendKeys(Keys.TAB)
                .keyDown(Keys.CONTROL)
                .sendKeys("v")
                .keyUp(Keys.CONTROL)
                .perform();

        // Multiple Actions Chain

        actions.moveToElement(fullName)
                .click()
                .keyDown(Keys.SHIFT)
                .sendKeys("hello")
                .keyUp(Keys.SHIFT)
                .doubleClick()
                .contextClick()
                .perform();

        driver.quit();

	}

}
