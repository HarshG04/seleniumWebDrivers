package seleniumWebDrivers.day22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

/*

Assignment
---------------
Open application "https://www.demoblaze.com/index.html"

1) Total number of links
2) Total number of images
3) Click on Any product link using linkText /partialLinkText
 */

public class Assignment {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.demoblaze.com/index.html");
        List<WebElement> links = driver.findElements(By.tagName("a"));
        List<WebElement> images = driver.findElements(By.tagName("img"));

        System.out.println("Total Number of links: "+links.size());
        System.out.println("Total Number of Images: "+images.size());

//        Thread.sleep(2000);
        driver.findElement(By.linkText("Nexus 6")).click();
//        Thread.sleep(2000);
        driver.findElement(By.partialLinkText("Home")).click();
//        Thread.sleep(2000);
        driver.findElement(By.partialLinkText("galaxy s6")).click();

        driver.quit();
    }
}
