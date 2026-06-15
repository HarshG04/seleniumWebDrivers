package seleniumWebDrivers.day37;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ZoomInZoomOut {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.worldometers.info/geography/flags-of-the-world/");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        Thread.sleep(1500);
        js.executeScript("document.body.style.zoom='50%'");
    }
}
