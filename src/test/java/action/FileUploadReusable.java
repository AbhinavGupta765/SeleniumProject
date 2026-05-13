package action;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class FileUploadReusable {
    WebDriver driver;
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    public void openUrl(String url) {
        driver.get(url);
    }

    // 🔹 Reusable upload method (Single + Multiple)
    public void uploadFiles(By locator, String... filePaths) {
        WebElement uploadElement = driver.findElement(locator);

        // Join multiple files with newline
        String files = String.join("\n", filePaths);

        uploadElement.sendKeys(files);
    }

    // 🔹 Click method
    public void click(By locator) {
        driver.findElement(locator).click();
    }

    // 🔹 Validate uploaded file names (UI text based)
    public boolean validateUploadedFiles(By locator, String... expectedFiles) {
        String actualText = driver.findElement(locator).getText();

        return Arrays.stream(expectedFiles)
                .allMatch(actualText::contains);
    }

    // 🔹 Validate using input field value (for multiple uploads)
    public boolean validateFromInputValue(By locator, String... expectedFiles) {
        String value = driver.findElement(locator).getAttribute("value");

        return Arrays.stream(expectedFiles)
                .allMatch(value::contains);
    }

    // 🔹 Tear down
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // 🔥 MAIN METHOD (Single + Multiple Usage)
    public static void main(String[] args) {

        FileUploadReusable obj = new FileUploadReusable();
        obj.setUp();

        // =========================
        // ✅ SINGLE FILE UPLOAD
        // =========================
        obj.openUrl("https://the-internet.herokuapp.com/upload");

        String singleFile = "C:\\Users\\YourName\\Desktop\\testfile.txt";

        obj.uploadFiles(By.id("file-upload"), singleFile);
        obj.click(By.id("file-submit"));

        boolean singleResult = obj.validateUploadedFiles(By.id("uploaded-files"), "testfile.txt");

        System.out.println("Single File Upload Result: " + singleResult);


        // =========================
        // ✅ MULTIPLE FILE UPLOAD
        // =========================
        obj.openUrl("https://www.w3schools.com/howto/howto_html_file_upload_button.asp");

        String file1 = "C:\\Users\\YourName\\Desktop\\file1.txt";
        String file2 = "C:\\Users\\YourName\\Desktop\\file2.txt";

        obj.uploadFiles(By.xpath("//input[@type='file']"), file1, file2);

        boolean multiResult = obj.validateFromInputValue(
                By.xpath("//input[@type='file']"),
                "file1.txt",
                "file2.txt"
        );

        System.out.println("Multiple File Upload Result: " + multiResult);

        obj.tearDown();
    }
}