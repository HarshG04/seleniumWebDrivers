package seleniumWebDrivers.day35;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class ActionsVsAction {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
        WebElement btn = driver.findElement(By.xpath("//span[text()='right click me']"));
        Actions act = new Actions(driver);
        Action action = act.contextClick(btn).build();

        action.perform();
    }
}
