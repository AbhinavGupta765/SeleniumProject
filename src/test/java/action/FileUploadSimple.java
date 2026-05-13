package action;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
public class FileUploadSimple {

	public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/upload");

        // Locate file input
        WebElement singleUpload = driver.findElement(By.id("file-upload"));

        // File path
        String singleFilePath = "C:\\Users\\YourName\\Desktop\\testfile.txt";

        // Upload file
        singleUpload.sendKeys(singleFilePath);

        // Click upload
        driver.findElement(By.id("file-submit")).click();

        // Validate uploaded file name
        String uploadedFileName = driver.findElement(By.id("uploaded-files")).getText();

        if (uploadedFileName.equals("testfile.txt")) {
            System.out.println("Single file upload successful");
        } else {
            System.out.println("Single file upload failed");
        }


        // =========================
        // ✅ Multiple file upload is implemented here 
        // =========================
        driver.get("https://www.w3schools.com/howto/howto_html_file_upload_button.asp");

        WebElement multiUpload = driver.findElement(By.xpath("//input[@type='file']"));

        String file1 = "C:\\Users\\YourName\\Desktop\\file1.txt";
        String file2 = "C:\\Users\\YourName\\Desktop\\file2.txt";

        // Upload multiple files (newline separated)
        multiUpload.sendKeys(file1 + "\n" + file2);

        // Validate using input field value
        String uploadedValues = multiUpload.getAttribute("value");

        if (uploadedValues.contains("file1.txt") && uploadedValues.contains("file2.txt")) {
            System.out.println("Multiple file upload successful");
        } else {
            System.out.println("Multiple file upload failed");
        }

        driver.quit();

	}

}
