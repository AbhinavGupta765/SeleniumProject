package svgBrokenlinksShadowDom;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

public class BrokenLinks {

    public static void main(String[] args) {
    	WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://example.com");

        List<WebElement> links = driver.findElements(By.tagName("a"));

        System.out.println("Total links: " + links.size());

        for (WebElement link : links) {
            String url = link.getAttribute("href");

            if (url == null || url.isEmpty()) {
                System.out.println("URL is empty or null");
                continue;
            }

            verifyLink(url);
        }

        driver.quit();
    }

    public static void verifyLink(String linkUrl) {
        try {
            URL url = new URL(linkUrl);
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.connect();

            int responseCode = httpURLConnection.getResponseCode();

            if (responseCode >= 400) {
                System.out.println(linkUrl + " --> Broken Link (Response: " + responseCode + ")");
            } else {
                System.out.println(linkUrl + " --> Valid Link (Response: " + responseCode + ")");
            }

        } catch (Exception e) {
            System.out.println(linkUrl + " --> Exception: " + e.getMessage());
        }
    }
}