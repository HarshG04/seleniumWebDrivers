package lecture;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class a3 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://swisnl.github.io/jQuery-contextMenu/demo/trigger-hover.html");

        WebElement element = driver.findElement(By.xpath("//span[text()='hover over me']"));
        Actions act = new Actions(driver);
        act.moveToElement(element).build().perform();
        Thread.sleep(1500);
        List<WebElement> list = driver.findElements(By.xpath("//ul[@class='context-menu-list context-menu-root']//li/span"));
        for(WebElement l : list) System.out.println(l.getText());

    }
}
